<?php

require_once('../connection.php');
require_once "../phpqrcode/qrlib.php";

$GLOBALS['connection'] = $pdo;

class Scholar
{
    private $db;

    function __construct()
    {
        $this->db = $GLOBALS['connection'];
    }

    function generateScholarQR($userId, $iskolarno)
    {
        // folder
        $folder = "../qrcodes/";

        if (!file_exists($folder)) {
            mkdir($folder, 0777, true);
        }

        $fileName = "qr_" . $userId . ".png";
        $filePath = $folder . $fileName;

        // generate QR 
        QRcode::png($iskolarno, $filePath, QR_ECLEVEL_L, 10);

        // update DB
        $stmt = $this->db->prepare("
            UPDATE scholars
            SET qrcode = :qr_path
            WHERE user_id = :user_id
        ");

        $stmt->execute([
            ':qr_path' => $fileName,
            ':user_id' => $userId
        ]);

        return $filePath;
    }

    function addScholar($firstname, $lastname, $brgy, $phonenumber, $email, $iskolarno, $password)
    {
        try {
            $this->db->beginTransaction();

            $stmt = $this->db->prepare("
                INSERT INTO users (username, password, role)
                VALUES (:iskolarno, :password, :role)
            ");

            $stmt->execute([
                ':iskolarno' => $iskolarno,
                ':password' => password_hash($password, PASSWORD_DEFAULT),
                ':role' => 'scholar'
            ]);

            $userId = $this->db->lastInsertId();

            $stmt = $this->db->prepare("
                INSERT INTO scholars
                (user_id, first_name, last_name, barangay, phonenumber, email)
                VALUES (:user_id, :firstname, :lastname, :brgy, :phonenumber, :email)
            ");

            $stmt->execute([
                ':user_id' => $userId,
                ':firstname' => $firstname,
                ':lastname' => $lastname,
                ':brgy' => $brgy,
                ':phonenumber' => $phonenumber,
                ':email' => $email,
            ]);

            // generate QR
            $this->generateScholarQR($userId, $iskolarno);

            $this->db->commit();
            return true;

        } catch (PDOException $e) {
            $this->db->rollBack();
            throw $e;
        }
    }

    function getAllScholars()
    {
        $stmt = $this->db->prepare("SELECT * FROM scholars");
        $stmt->execute();

        return $stmt->fetchAll(PDO::FETCH_ASSOC);
    }
}

$schoobj = new Scholar();
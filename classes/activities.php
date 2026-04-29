<?php

require_once('../connection.php');
$GLOBALS['connection'] = $pdo;

class Activities {
    private $db;

    function __construct()
    {
        $this->db = $GLOBALS['connection'];
    }

    function createActivity($name, $status, $date, $starttime, $endtime, $venue, $classification, $barangay, $info, $semester){
        try {
            $this->db->beginTransaction();

            $stmt = $this->db->prepare("INSERT INTO activities
                (activityname, status, date, start_time, end_time, venue, classification, barangay, info, semester)
                VALUES (:name, :status, :date, :starttime, :endtime, :venue, :classification, :barangay, :info, :semester)");

            $result = $stmt->execute([
                ':name' => $name,
                ':status' => $status,
                ':date' => $date,
                ':starttime' => $starttime,
                ':endtime' => $endtime,
                ':venue' => $venue,
                ':classification' => $classification,
                ':barangay' => $barangay,
                ':info' => $info,
                ':semester' => $semester
            ]);

            if ($result) {
                $this->db->commit();
                return true;
            } else {
                $this->db->rollBack();
                return false;
            }

        } catch (PDOException $e) {
            $this->db->rollBack();
            throw $e;
        }
    }

    function getActivitiesOfActiveSem($semid){
        $stmt = $this->db->prepare("SELECT * FROM activities where semester = $semid");
        $stmt->execute();

        return $stmt->fetchAll(PDO::FETCH_ASSOC);
    }
}

$actobj = new Activities();

?>
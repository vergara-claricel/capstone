<?php
require "../save_scholar.php"

?>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin | Create Scholar </title>
</head>

<body>

<div id="scholarlist">

</div>

    <div id="scholarform">
        <form method="POST">
            <label for="first_name">First Name</label>
            <input type="text" name="first_name" id="first_name">
            <label for="last_name">Last Name</label>
            <input type="text" name="last_name" id="last_name">

            <label for="barangay">Barangay</label>
            <select name="barangay">
                <option value="Atilano Ricardo">Atilano Ricardo</option>
                <option value="Bagumbayan">Bagumbayan</option>
                <option value="Banawang">Banawang</option>
                <option value="Binuangan">Binuangan</option>
                <option value="Binukawan">Binukawan</option>
                <option value="Ibis">Ibis</option>
                <option value="Ibaba">Ibaba</option>
                <option value="Pag-asa">Pag-asa</option>
                <option value="Parang">Parang</option>
                <option value="Paysawan">Paysawan</option>
                <option value="Quinawan">Quinawan</option>
                <option value="San Antonio">San Antonio</option>
                <option value="Saysain">Saysain</option>
                <option value="Tabing-Ilog">Tabing-Ilog</option>
            </select>

            <label for="phonenumber">Phone Number</label>
            <input type="number" name="phonenumber" id="phonenumber">

            <label for="email">Email Address</label>
            <input type="email" name="email" id="email">

            <label for="iskolarno">Iskolar No. </label>
            <input type="text" name="iskolarno" id="iskolarno">

            <label for="password">Password</label>
            <input type="password" name="password" id="password">


            <button type="submit" name="create_scholar">Add Scholar</button>

        </form>
    </div>


</body>

</html>
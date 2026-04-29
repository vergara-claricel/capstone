<?php

require "../save_activity.php";

?>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin | Create Activity </title>
</head>

<body>

    <h1><?= $activeSemName; ?></h1>

    <div id="activity_list">
        <table border="1">
            <?php
            $allacts = $actobj->getActivitiesOfActiveSem($activeSemID);
            print_r($allacts);
            ?>
            <thead>
                <tr>
                    <th>Activity Name</th>
                    <th>Date</th>
                    <th>Semester</th>
                    <th>Status</th>
                    <th>Classification</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <?php foreach ($allacts as $row): ?>
                    <tr>
                        <td><?= $row['activityname'] ?></td>
                        <td><?= (new DateTime($row['date']))->format('M d, Y')?></td>
                        <td><?= $activeSemName ?></td>
                        <td><?= $row['status'] ?></td>
                        <td><?= $row['classification'] ?></td>
                    </tr>
                <?php endforeach; ?>
            </tbody>
        </table>

    </div>

    <div id="activity_form">
        <form method="POST">
            <label for="activityname">Activity Name</label>
            <input type="text" name="activityname" id="activityname">
            <label for="last_name">Last Name</label>
            <select name="activity_status">
                <option value="Upcoming">Upcoming</option>
                <option value="Active">Active</option>
                <option value="Completed">Completed</option>
            </select>

            <label for="activitydate">Activity Date</label>
            <input type="date" name="activitydate" id="activitydate">

            <label for="start_time">Start Time</label>
            <input type="time" name="start_time" id="start_time">
            <label for="end_time">End Time</label>
            <input type="time" name="end_time" id="end_time">

            <label for="venue">Venue</label>
            <input type="text" name="venue" id="venue">

            <select name="classification">
                <option value="Municipal">Municipal</option>
                <option value="Barangay">Barangay</option>
            </select>

            <hidden>
                <label for="barangay">Select Barangay</label>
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
            </hidden>

            <label for="activityinfo">More Activity Info: </label>
            <textarea name="activityinfo" id="activityinfo"></textarea>

            <button type="submit" name="create_activity">CREATE</button>

        </form>
    </div>



</body>

</html>
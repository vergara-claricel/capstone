<?php

require "../save_semester.php";

?>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin | Semester </title>
    <style>
        
    </style>
</head>
<body>

<h1>Semester</h1>

<div id="sem_area_1">
    <div id="setsem">
        <form method="POST">
            <?php
            $allsem = $semobj->getAllSemester(); ?>
            <select name="activesem" id="activesem">

            <?php foreach ($allsem as $sem):?>
            <option value="<?= $sem['sem_id'] ?>"
                <?= ($sem['semester_status'] == 'active') ? 'selected' : '' ?>>
                <?= $sem['semester_name'] ?></option>
            <?php endforeach;?>
            </select>
            <button type="submit" name="update_sem">Update</button>
        </form>
    </div>

    <div id="semlist">
        <table border="1">
            <thead>
                <tr>
                    <th>Semester Name</th>
                    <th>Duration</th>
                    <th>Status</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                
                <?php foreach ($allsem as $row): ?>
                <tr>
                    <td><?= $row['semester_name'] ?></td>
                    <td><?= (new DateTime($row['semester_start']))->format('M d, Y') . ' - '. (new DateTime($row['semester_end']))->format('M d, Y') ?></td>
                    <td><?= $row['semester_status'] ?></td>
                </tr>
                <?php endforeach; ?>
            </tbody>
        </table>
    </div>
</div>

<div id="semform">
    <form method="POST">
        <label for="semester_name">Semester Name</label>
        <input type="text" name="semester_name" id="semester_name">

        <label for="semester_start">Start Date</label>
        <input type="date" name="semester_start" id="semester_start">

        <label for="semester_end">End Date</label>
        <input type="date" name="semester_end" id="semester_end">

        <label for="rb_status">Semester Status</label>
        <div id="rb_status">
            
            <input type="radio" name="semester_status" value="inactive">
            <label for="inactive">Inactive</label>
            
            <input type="radio" name="semester_status" value="active">
            <label for="active">Active</label>
        </div>
    <button type="submit" name="create_sem">CREATE SEM</button>
    </form>
</div>

    
</body>
</html>

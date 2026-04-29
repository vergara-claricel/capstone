<?php

require "../vendor/autoload.php";

use Endroid\QrCode\Builder\Builder;
use Endroid\QrCode\Writer\PngWriter;

$data = $_POST['iskolarno'] ?? 'default';

$result = new Builder(
    writer: new PngWriter(),
    data: $data,
    size: 300,
    margin: 10
);

$qr = $result->build();

header('Content-Type: ' . $qr->getMimeType());
echo $qr->getString();

?>
<?php
header('Content-Type: application/json');
header('Access-Control-Allow-Origin: *');

$username = isset($_GET['name']) ? $_GET['name'] : 'Anonymous';

$response = [
    'service' => 'user-service',
    'username' => $username,
    'timestamp' => date('Y-m-d H:i:s'),
    'status' => 'active'
];

echo json_encode($response);
?>
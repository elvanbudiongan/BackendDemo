<?php
// 1. DATA (Implementation Phase)
$stored_password = "password123"; 

// 2. INPUT (Simulated from a UI Design)
$user_input = $_GET['pass'] ?? ""; 

echo "<h1>Login Logic Bridge</h1>";
echo "Attempted Password: " . htmlspecialchars($user_input) . "<br><br>";

// 3. THE BRIDGE (Translating the Flowchart Diamond)
if ($user_input == $stored_password) {
    // SUCCESS PATH
    echo "<b style='color:green;'>ACCESS GRANTED:</b> Logic followed the 'YES' path.";
} else {
    // FAILURE PATH
    echo "<b style='color:red;'>ACCESS DENIED:</b> Logic followed the 'NO' path.";
}


?>

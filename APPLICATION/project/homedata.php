<?php
	require 'conn.php';
	if (isset($_POST['submit'])) {

		$n = $_POST['name'];
		//$img = $_POST['pic'];

		$query = "INSERT INTO language(name,image) VALUES ('".$n."','".$_FILES['pic']['name']."')";
		$data = mysqli_query($conn,$query)or die("Error In Insert query");
		if ($data) {
			echo "Data Insert";
		}else{
			echo " : Data Failed";
		}
	}	
?>
<?php
		if (isset($_POST['submit'])) {
			if($_FILES['pic']['size']>0){
				//echo "File Name : ".$_FILES['image']['name']."<br>";
				//echo "File Size : ".$_FILES['image']['size']."<br>";
				//echo "File Temp Name : ".$_FILES['image']['tmp_name']."<br>";
				//echo "File Type : ".$_FILES['image']['type']."<br>";
				move_uploaded_file($_FILES['pic']['tmp_name'],"upload/".$_FILES['pic']['name']);
			}
		}
?>
<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<title>Home Data</title>
</head>
<body>
	<form method="post" enctype="multipart/form-data">
		name : <input type="text" name="name">
		select your file : <input type="file" name="pic">
		<input type="submit" name="submit" value="upload">
	</form>
</body>
</html>
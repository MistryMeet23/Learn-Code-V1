<?php
	$con = mysqli_connect("localhost","root","","sub_data");
	$response = array();
	if($con){
		$sql = "SELECT * FROM language";
		$result = mysqli_query($con,$sql);
		if($result){
			header("Content-Type: JSON");
			$i = 0;
			while ($row = mysqli_fetch_assoc($result)){
				$response[$i]['id']=$row['id'];
				$response[$i]['name'] = $row['name'];
				$response[$i]['image'] = $row['image'];
				$i++;
			}
			echo json_encode($response, JSON_PRETTY_PRINT);
		}
	}
	else  {
		echo "Data Base Failed";
	}
?>
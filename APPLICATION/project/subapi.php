<?php
	$con = mysqli_connect("localhost","root","","sub_data");
	$response = array();
	if($con){
		$sql = "SELECT * FROM homedata where lan_id = ".$_REQUEST['lid'];
		$result = mysqli_query($con,$sql);
		if($result){
			header("Content-Type: JSON");
			$i = 0;
			while ($row = mysqli_fetch_assoc($result)){

				$response[$i]['id']=$row['id'];
				$response[$i]['lan_id'] = $row['lan_id'];
				$response[$i]['title'] = $row['title'];
				$response[$i]['link'] = $row['link'];
				$i++;
			}
			echo json_encode($response, JSON_PRETTY_PRINT);
		}
	}
	else  {
		echo "Data Base Failed";
	}
?>
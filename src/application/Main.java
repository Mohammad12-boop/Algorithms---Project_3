package application;
	
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import linkedList.LinkedList;
import linkedList.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;


public class Main extends Application {
	
	LinkedList <Capitals> capList;
	Flights cap[]= new Flights[0];
	LinkedList<Capitals> capOfFlights;
	TextField tfDistance, tfCost, tfTime;
	
	@Override
	public void start(Stage primaryStage) {
		
		Image im= new Image("Map8.png");
		ImageView imV= new ImageView(im);
		
		StackPane Image= new StackPane();
		Image.getChildren().add(imV);
		Image.setStyle("-fx-border-width: 10px; -fx-border-color: green");
		Image.setMaxWidth(1100);
		Image.setMaxHeight(700);
		
		imV.setFitWidth(1100);
		imV.setFitHeight(700);
		
		HBox basePane= new HBox(20);
		basePane.setAlignment(Pos.CENTER);
		basePane.setPadding(new Insets(11,12,13,14));
		basePane.getChildren().add(Image);
		basePane.setStyle("-fx-border-width: 10px; -fx-border-color: black");
		
		
		
		basePane.setPrefHeight(600);
		
		readCapitalsFromFile();
		
//		for (int i=0; i<cap.length; i++) {
//			
//			System.out.println("Index: "+i+": \n"+cap[i].toString()+"\n");
//			
//		}
		
		Capitals cbCap[]= new Capitals[capOfFlights.length()];
		int index=0;
		
		Node<Capitals> curr1=capOfFlights.getHead();
		while(curr1!=null) {
			
			cbCap[index]=curr1.getData();
			index++;
			
			curr1=curr1.getNext();

		}
		
//		capList.traverse();
		
		System.out.println("\n");


		ImageView imV2= new ImageView(new Image("bullet.png"));
		ImageView imV3= new ImageView(new Image("bullet.png"));
		Image.getChildren().add(imV2);
		Image.getChildren().add(imV3);

		double x1= imV.getFitWidth()/-2.0000;
		double y1= imV.getFitHeight()/-2.0000;
		
		double x2= imV.getFitWidth()/2.0000;
		double y2= imV.getFitHeight()/2.0000;
		
		imV2.setTranslateX(x1);
		imV2.setTranslateY(y1);
		
		imV3.setTranslateX(x2);
		imV3.setTranslateY(y2);
		
//----------------------------------------------------------------------------------
		
		Label lblPath, lblDistance, lblCost, lblTime;
		ComboBox <Capitals>cbSource, cbTarget;
		ComboBox <String> cbFilter;
		TextArea tfPath;
		Button btRun, btReset;
		
		Label lblSource= new Label("Source: ");
		lblSource.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 20));
		
		cbSource= new ComboBox<>();
//		cbSource.setPromptText("Source");
		cbSource.getItems().add(new Capitals("Source"));
		cbSource.setValue(new Capitals("Source"));
		cbSource.setPrefSize(150, 30);
		cbSource.setStyle(/*"-fx-background-color: B17F03;*/ "-fx-font-size: 15px; -fx-font-weight: bold;");
		cbSource.getItems().addAll(cbCap);
		
		HBox sourcePane= new HBox(15);
		sourcePane.setAlignment(Pos.CENTER);
		sourcePane.setPadding(new Insets(12,12,12,12));
		sourcePane.getChildren().addAll(lblSource, cbSource);
		
		Label lblTarget= new Label("Target: ");
		lblTarget.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 20));
		
		cbTarget= new ComboBox<>();
//		cbTarget.setPromptText("Target");
		cbTarget.getItems().add(new Capitals("Target"));
		cbTarget.setValue(new Capitals("Target"));
		cbTarget.setPrefSize(150, 30);
		cbTarget.setStyle(/*"-fx-background-color: B17F03;*/ "-fx-font-size: 15px; -fx-font-weight: bold;");
		cbTarget.getItems().addAll(cbCap);
		
		HBox targetPane= new HBox(15);
		targetPane.setAlignment(Pos.CENTER);
		targetPane.setPadding(new Insets(12,12,12,12));
		targetPane.getChildren().addAll(lblTarget, cbTarget);
		
		Label lblFilter= new Label("Filter: ");
		lblFilter.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 20));
		
		cbFilter= new ComboBox<>();
		cbFilter.setPromptText("Filter");
		cbFilter.setPrefSize(150, 30);
		cbFilter.setStyle(/*"-fx-background-color: B17F03;*/ "-fx-font-size: 15px; -fx-font-weight: bold;");
		cbFilter.getItems().addAll("Distance", "Cost", "Time");
		
		HBox filterPane= new HBox(15);
		filterPane.setAlignment(Pos.CENTER);
		filterPane.setPadding(new Insets(12,12,12,12));
		filterPane.getChildren().addAll(lblFilter, cbFilter);
		
		btRun= new Button("Run");
		btRun.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 15));

		btReset= new Button("Reset");
		btReset.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 15));

		HBox btRunResetPane= new HBox(20);
		btRunResetPane.setAlignment(Pos.CENTER);
		btRunResetPane.setPadding(new Insets(12,12,12,12));
		btRunResetPane.getChildren().addAll(btRun, btReset);
		
		Text lblError= new Text();
		lblError.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 20));
		lblError.setFill(Color.RED);
		
		
		lblPath= new Label("Path:");
		lblPath.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 20));
		
		tfPath= new TextArea();
		tfPath.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 20));
		tfPath.setEditable(false);
		tfPath.setMaxWidth(300);
		
		VBox pathPane= new VBox(10);
		pathPane.setAlignment(Pos.CENTER);
		pathPane.getChildren().addAll(lblPath, tfPath);
		
		lblDistance= new Label("Distance:");
		lblDistance.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 20));

		tfDistance= new TextField();
		tfDistance.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 20));
		tfDistance.setEditable(false);
		tfDistance.setMaxSize(200, 30);
		
		VBox distancePane= new VBox(10);
		distancePane.setAlignment(Pos.CENTER);
		distancePane.getChildren().addAll(lblDistance, tfDistance);
		
		lblCost= new Label("Cost:");
		lblCost.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 20));

		tfCost= new TextField();
		tfCost.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 20));
		tfCost.setEditable(false);
		tfCost.setMaxSize(200, 30);
		
		VBox costPane= new VBox(10);
		costPane.setAlignment(Pos.CENTER);
		costPane.getChildren().addAll(lblCost, tfCost);
		
		lblTime= new Label("Time:");
		lblTime.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 20));

		tfTime= new TextField();
		tfTime.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 20));
		tfTime.setEditable(false);
		tfTime.setMaxSize(200, 30);
		
		VBox timePane= new VBox(10);
		timePane.setAlignment(Pos.CENTER);
		timePane.getChildren().addAll(lblTime, tfTime);
		
		VBox rightPane= new VBox(20);
		rightPane.setAlignment(Pos.CENTER);
		rightPane.setPadding(new Insets(12,12,12,12));
		rightPane.getChildren().addAll(sourcePane, targetPane, filterPane, btRunResetPane, lblError, pathPane, distancePane, costPane, timePane);
		rightPane.setStyle("-fx-border-width: 10px; -fx-border-color: red");
		
		basePane.getChildren().add(rightPane);
		
//----------------------------------------------------------------------------------
		
		ImageView srcPoint= new ImageView(new Image("placeholder1.png"));
		ImageView srcPoint1= new ImageView(new Image("points.png"));
		
		ImageView tarPoint= new ImageView(new Image("placeholder2.png"));
		ImageView tarPoint1= new ImageView(new Image("points.png"));
		
		Node<Capitals> curr=capList.getHead();
		while(curr!=null) {
		
			ImageView imV4= new ImageView(new Image("points (3).png"));
			Image.getChildren().add(imV4);
			
			double x= (imV.getFitWidth()*(curr.getData().getY()+180)/360)-(imV.getFitWidth()/2.0000);
			double y= (imV.getFitHeight()*(90-curr.getData().getX())/180)-(imV.getFitHeight()/2.0000);
			
			imV4.setTranslateX(x);
			imV4.setTranslateY(y);
			
			Button name= new Button(curr.getData().getCapital());
			name.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 12));
			name.setStyle("-fx-background-color: rgba(217,217,217,0.7); -fx-background-radius: 10");
			Image.getChildren().add(name);
			
			name.setTranslateX(x);
			name.setTranslateY(y-25);
			name.setDisable(false);
			name.setVisible(false);

			imV4.setOnMouseEntered(e->{
				
				name.setVisible(true);
			});
			
			imV4.setOnMouseExited(e->{
				
				name.setVisible(false);
			});
			
			imV4.setOnMouseClicked(e-> {
				
				if (cbSource.getValue().getCapital().equalsIgnoreCase("Source") && cbTarget.getValue().getCapital().equalsIgnoreCase("Target")) {
					
					Image.getChildren().remove(srcPoint);
					Image.getChildren().remove(srcPoint1);
					
					Image.getChildren().add(srcPoint1);
					Image.getChildren().add(srcPoint);
					
					cbSource.setValue(new Capitals(name.getText()));
					
					srcPoint.setTranslateX(x);
					srcPoint.setTranslateY(y-17);
					
					srcPoint1.setTranslateX(x);
					srcPoint1.setTranslateY(y);
					
				}else if (!cbSource.getValue().getCapital().equalsIgnoreCase("Source") && cbTarget.getValue().getCapital().equalsIgnoreCase("Target")) {
					
					Image.getChildren().remove(tarPoint);
					Image.getChildren().remove(tarPoint1);
					
					Image.getChildren().add(tarPoint1);
					Image.getChildren().add(tarPoint);
					
					cbTarget.setValue(new Capitals(name.getText()));
					
					tarPoint.setTranslateX(x);
					tarPoint.setTranslateY(y-17);
					
					tarPoint1.setTranslateX(x);
					tarPoint1.setTranslateY(y);
					
				}
				
			});
			
			srcPoint1.setOnMouseClicked(eh-> {
				
				Image.getChildren().remove(srcPoint);
				Image.getChildren().remove(srcPoint1);
				
				cbSource.setValue(new Capitals("Source"));
			});
			
			tarPoint1.setOnMouseClicked(eh-> {
				
				Image.getChildren().remove(tarPoint);
				Image.getChildren().remove(tarPoint1);
				
				cbTarget.setValue(new Capitals("Target"));
			});
			
			curr=curr.getNext();
			
		}

//----------------------------------------------------------------------------------

		cbSource.setOnAction(e-> {
			
			if (!cbSource.getValue().getCapital().equalsIgnoreCase("Source")) {
				
				Image.getChildren().remove(srcPoint);
				Image.getChildren().remove(srcPoint1);
				Image.getChildren().add(srcPoint1);
				Image.getChildren().add(srcPoint);
				
				Capitals temp = cbSource.getValue();
				
				double x= (imV.getFitWidth()*(temp.getY()+180)/360)-(imV.getFitWidth()/2.0000);
				double y= (imV.getFitHeight()*(90-temp.getX())/180)-(imV.getFitHeight()/2.0000);
				
				srcPoint.setTranslateX(x);
				srcPoint.setTranslateY(y-17);
				
				srcPoint1.setTranslateX(x);
				srcPoint1.setTranslateY(y);
			}
		});
		
//----------------------------------------------------------------------------------

		cbTarget.setOnAction(e-> {
			
			if (!cbTarget.getValue().getCapital().equalsIgnoreCase("Target")) {
				
				Image.getChildren().remove(tarPoint);
				Image.getChildren().remove(tarPoint1);
				Image.getChildren().add(tarPoint1);
				Image.getChildren().add(tarPoint);
				
				Capitals temp = cbTarget.getValue();
				
				double x= (imV.getFitWidth()*(temp.getY()+180)/360)-(imV.getFitWidth()/2.0000);
				double y= (imV.getFitHeight()*(90-temp.getX())/180)-(imV.getFitHeight()/2.0000);
				
				tarPoint.setTranslateX(x);
				tarPoint.setTranslateY(y-17);
				
				tarPoint1.setTranslateX(x);
				tarPoint1.setTranslateY(y);
			}
		});
		
//----------------------------------------------------------------------------------
	
		DijTable dijTable[]= new DijTable[capOfFlights.length()+1];
		
//		System.out.println(capOfFlights.length()+"\n");
		
		btRun.setOnAction(e-> {
			
			if (cbSource.getValue().getCapital().equalsIgnoreCase("Source") || cbTarget.getValue().getCapital().equalsIgnoreCase("Target") || cbFilter.getValue() == null) {
				
				lblError.setText("You missed enter something,\n please check");
				btRun.setDisable(true);
				cbSource.setDisable(true);
				cbTarget.setDisable(true);
				cbFilter.setDisable(true);
				
			}else {
				
				if (cbSource.getValue().getCapital().equalsIgnoreCase(cbTarget.getValue().getCapital())) {
					
					lblError.setText("The source & target must be \ndifferent, please check");
					btRun.setDisable(true);
					cbSource.setDisable(true);
					cbTarget.setDisable(true);
					cbFilter.setDisable(true);
					
				}else {
					
					btRun.setDisable(true);
					cbSource.setDisable(true);
					cbTarget.setDisable(true);
					cbFilter.setDisable(true);
					
					lblError.setText("");
					String filter= cbFilter.getValue();
					
					Dijkstra(cbSource.getValue(), capOfFlights, dijTable, filter);
					printInfo(dijTable, cbTarget.getValue().getCapital());
					String path= "";
					tfPath.setText(printPath(cbTarget.getValue(), dijTable, path));
					
	//				System.out.println("\n\n----------------------------------------------------------\n\n");
					
	//				for (int i=0; i<dijTable.length; i++) {
	//					
	//					if (dijTable[i] != null) {
	//						
	//						System.out.println(dijTable[i].toString());
	//					}
	//				}
					
	//				System.out.println(printPath(cbTarget.getValue(), dijTable, path));
	//				
	//				System.out.println(printPath(cbTarget.getValue(), dijTable, path).replaceAll(" ",""));
					
					String capFlight[]= printPath(cbTarget.getValue(), dijTable, path).replaceAll(" ","").split("to");
					
					for (int i=0; i<capFlight.length; i+=2) {
						
						if (i+1 <capFlight.length) {
						
							Capitals capital1= capOfFlights.find(new Capitals(capFlight[i])).getData();
							Capitals capital2= capOfFlights.find(new Capitals(capFlight[i+1])).getData();
							
							double xStart= (imV.getFitWidth()*(capital1.getY()+180)/360)-(imV.getFitWidth()/2.0000);
							double yStart= (imV.getFitHeight()*(90-capital1.getX())/180)-(imV.getFitHeight()/2.0000);
							
							double xEnd= (imV.getFitWidth()*(capital2.getY()+180)/360)-(imV.getFitWidth()/2.0000);
							double yEnd= (imV.getFitHeight()*(90-capital2.getX())/180)-(imV.getFitHeight()/2.0000);
						
//					        Line line= new Line(xStart, yStart, xEnd, yEnd);
							
	//						line.setTranslateX(xStart);
	//						line.setTranslateY(yStart);
							
	//						line.setTranslateX(xEnd-xStart);
	//						line.setTranslateY(yEnd-yStart);
							
	//						line.startXProperty().bind(imageView1.translateXProperty().add(Image.widthProperty().divide(2)));
	//					    line.startYProperty().bind(imageView1.translateYProperty().add(Image.heightProperty().divide(2)));
	//
	//					    line.endXProperty().bind(imageView2.translateXProperty().add(Image.widthProperty().divide(2)));
	//					    line.endYProperty().bind(imageView2.translateYProperty().add(Image.heightProperty().divide(2)));
						    
	//					    line.setTranslateX(xStart);
	//						line.setTranslateY(yStart);
	//						line.setStartX(xStart);
	//						line.setStartY(yStart);
	//						line.setEndX(xEnd);
	//						line.setEndY(yEnd);
	//						line.setTranslateX(xEnd-xStart);
	//						line.setTranslateY(yEnd-yStart);
							
	//						line.setStroke(Color.DARKBLUE);
	//						line.setStrokeWidth(4);
	//						Image.getChildren().add(line);
							
						}else {
							
							Capitals capital1= capList.find(new Capitals(capFlight[i-1])).getData();
							Capitals capital2= capList.find(new Capitals(capFlight[i])).getData();
							
							double xStart= (imV.getFitWidth()*(capital1.getY()+180)/360)-(imV.getFitWidth()/2.0000);
							double yStart= (imV.getFitHeight()*(90-capital1.getX())/180)-(imV.getFitHeight()/2.0000);
							
							double xEnd= (imV.getFitWidth()*(capital2.getY()+180)/360)-(imV.getFitWidth()/2.0000);
							double yEnd= (imV.getFitHeight()*(90-capital2.getX())/180)-(imV.getFitHeight()/2.0000);
							
	//						Line line= new Line(xStart, yStart, xEnd, yEnd);
	//						line.setStroke(Color.DARKBLUE);
	//						line.setStrokeWidth(3);
	//						Image.getChildren().add(line);
						}
						
					}
					
				}
			}
			
		});
		
//----------------------------------------------------------------------------------

		btReset.setOnAction(e-> {
			
			btRun.setDisable(false);
			cbSource.setDisable(false);
			cbTarget.setDisable(false);
			cbFilter.setDisable(false);
			
			cbSource.setValue(new Capitals("Source"));
			cbTarget.setValue(new Capitals("Target"));
			cbFilter.setValue("Filter");
			lblError.setText("");
			
			Image.getChildren().remove(srcPoint);
			Image.getChildren().remove(srcPoint1);
			Image.getChildren().remove(tarPoint);
			Image.getChildren().remove(tarPoint1);
			
			tfPath.clear();
			tfDistance.clear();
			tfCost.clear();
			tfTime.clear();
			
		});
		
		
		
//----------------------------------------------------------------------------------

		Scene scene = new Scene(basePane,1500,800);
		primaryStage.setTitle("Air_Traffic");
		primaryStage.setScene(scene);
		primaryStage.show();
		
	}
	
	public static void main(String[] args) {
		launch(args);
	}
	
//-------------------------------------------------------------------------------

	public void printInfo(DijTable dijTable[], String target) {
		
		for (int i=0; i<dijTable.length; i++) {
			
			if (dijTable[i].capital.equalsIgnoreCase(target)) {
				
				tfDistance.setText(dijTable[i].distance+" km");
				tfCost.setText(dijTable[i].cost+" $");
				tfTime.setText(dijTable[i].time+" min");
				break;
			}
		}
	}
	
//-------------------------------------------------------------------------------

	public void Dijkstra(Capitals capitalStart, LinkedList<Capitals> capOfFlights, DijTable dijTable[], String filter) {
		
		initializeTable(capitalStart, capOfFlights, dijTable);
		
		for ( ; ; ) {
			
			Capitals vertex= null;
			int minCost = Integer.MAX_VALUE;
			int minTime = Integer.MAX_VALUE;
			double minDistance= Double.MAX_VALUE;
			
			int indexOfVertex=0;
			
			for (int i=0; i<dijTable.length; i++) {
				
				if (filter.equalsIgnoreCase("Distance")) {
				
					if (dijTable[i] != null) {
						
						if (!(dijTable[i].known) && dijTable[i].distance < minDistance) {
							
							vertex= capOfFlights.find(new Capitals(dijTable[i].capital)).getData();
							minDistance= dijTable[i].distance;
							indexOfVertex=i;
						}
					}
					
				}else if (filter.equalsIgnoreCase("Cost")) {
					
					if (dijTable[i] != null) {
						
						if (!(dijTable[i].known) && dijTable[i].cost < minCost) {
							
							vertex= capOfFlights.find(new Capitals(dijTable[i].capital)).getData();
							minCost= dijTable[i].cost;
							indexOfVertex=i;
						}
					}
				}else if (filter.equalsIgnoreCase("Time")) {
					
					if (dijTable[i] != null) {
						
						if (!(dijTable[i].known) && dijTable[i].time < minTime) {
							
							vertex= capOfFlights.find(new Capitals(dijTable[i].capital)).getData();
							minTime= dijTable[i].time;
							indexOfVertex=i;
						}
					}
				}
			}
			
			if (vertex == null) {
				
				break;
			}
			
			dijTable[indexOfVertex].known= true;
			
			LinkedList<Flights> adjacents= find(new Flights(vertex)).getToCapitls();
			
			Node<Flights> curr=adjacents.getHead();
			while(curr!=null) {
				
				for (int i=0; i<dijTable.length; i++) {
					
					if (dijTable[i] != null) {
						
						if (!(dijTable[i].known) && dijTable[i].capital.equalsIgnoreCase(curr.getData().toCap.getCapital())) {
							
							if (filter.equalsIgnoreCase("Distance")) {
								
								if (dijTable[indexOfVertex].distance + curr.getData().distance < dijTable[i].distance) {
									
									dijTable[i].distance= dijTable[indexOfVertex].distance + curr.getData().distance;
									dijTable[i].cost= dijTable[indexOfVertex].cost + curr.getData().cost;
									dijTable[i].time= dijTable[indexOfVertex].time + curr.getData().time;
									dijTable[i].path= vertex.getCapital();
								}
							
							}else if (filter.equalsIgnoreCase("Cost")) {
								
								if (dijTable[indexOfVertex].cost + curr.getData().cost < dijTable[i].cost) {
									
									dijTable[i].cost= dijTable[indexOfVertex].cost + curr.getData().cost;
									dijTable[i].distance= dijTable[indexOfVertex].distance + curr.getData().distance;
									dijTable[i].time= dijTable[indexOfVertex].time + curr.getData().time;
									dijTable[i].path= vertex.getCapital();
								}
								
							}else if (filter.equalsIgnoreCase("Time")) {
								
								if (dijTable[indexOfVertex].time + curr.getData().time < dijTable[i].time) {
									
									dijTable[i].time= dijTable[indexOfVertex].time + curr.getData().time;
									dijTable[i].distance= dijTable[indexOfVertex].distance + curr.getData().distance;
									dijTable[i].cost= dijTable[indexOfVertex].cost + curr.getData().cost;
									dijTable[i].path= vertex.getCapital();
								}
							}
						}
					}
				}
				
				curr=curr.getNext();
			}
			
		}
	}
	
	public DijTable getVertex(Capitals capital, DijTable dijTable[]) {
		
		for (int i=0; i<dijTable.length; i++) {
			
			if (dijTable[i].capital.equalsIgnoreCase(capital.getCapital())) {
				
				return dijTable[i];
			}
			
		}
		
		return null;
		
	}
	
	public void initializeTable(Capitals capitalStart, LinkedList<Capitals> capOfFlights, DijTable dijTable[]) {
		
		dijTable[0]= new DijTable(capitalStart.getCapital());
		dijTable[0].distance= 0;
		dijTable[0].cost= 0;
		dijTable[0].time= 0;
		
		int index=1;
		
		Node<Capitals> curr=capOfFlights.getHead();
		while(curr!=null) {
			
			if (!curr.getData().equals(capitalStart)) {
				
				dijTable[index]=new DijTable(curr.getData().getCapital());
				index++;
			}
			curr=curr.getNext();

		}
	}
	
	public String printPath(Capitals capital, DijTable dijTable[], String path) {
		
		if (capital.getCapital() != "") {
			
			DijTable dijVer= getVertex(capital, dijTable);
	
			if (capOfFlights.find(new Capitals(dijVer.path)) != null) {
						
				path+= printPath(capOfFlights.find(new Capitals(dijVer.path)).getData(), dijTable, path);
				path+=" to ";
						
			}
			
		}
		
		path+=capital.getCapital();
		
		return path;
		
	}
	
	
	
//-------------------------------------------------------------------------------
	
	public void readCapitalsFromFile() {
		
		File file= new File("myFile.txt");
		
		try {
			
			Scanner sc= new Scanner(file);
			
			String s= sc.nextLine();
			
			try {
				
				String no[]=s.split(":");
				
				int noOfCapitals= Integer.parseInt(no[0]);
				int noOfEdge= Integer.parseInt(no[1]);
				capList= new LinkedList<>();
				capOfFlights= new LinkedList<>();
				
				int index=0;
				
				while (sc.hasNextLine()) {
					
					if(index < noOfCapitals) {
						
						String info[]= sc.nextLine().split(":");
						
						capList.insert(new Capitals(info[0], Double.parseDouble(info[1]), Double.parseDouble(info[2])));
						
						index++;
					
					}else {
						
						String info[]= sc.nextLine().split(":");
						
						if (find(new Flights(new Capitals(info[0]))) == null) {
						
							cap= addElement(cap, cap.length, new Flights(capList.find(new Capitals(info[0])).getData()));
							
						}
						
						if (find(new Flights(new Capitals(info[1]))) == null) {
							
							cap= addElement(cap, cap.length, new Flights(capList.find(new Capitals(info[1])).getData()));
						}
						
						double distance= getDistance(capList.find(new Capitals(info[0])).getData(), capList.find(new Capitals(info[1])).getData());
						find(new Flights(new Capitals(info[0]))).getToCapitls().insert(new Flights(capList.find(new Capitals(info[1])).getData(), distance, Integer.parseInt(info[2]), Integer.parseInt(info[3])));
						capOfFlights.insert(capList.find(new Capitals(info[0])).getData());
						capOfFlights.insert(capList.find(new Capitals(info[1])).getData());
					}
					
				}
				
			
			}catch (IllegalArgumentException ex) { 
				
				ex.printStackTrace();
			}
				
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
	}
	
//-------------------------------------------------------------------------------

	public double getDistance(Capitals capital1, Capitals capital2) {
		
		double radiusOfEarth= 6378.1;
		
		double x1Rad= Math.toRadians(capital1.getX());
		double x2Rad= Math.toRadians(capital2.getX());
		double y1Rad= Math.toRadians(capital1.getY());
		double y2Rad= Math.toRadians(capital2.getY());
		
		double deltaX= x2Rad-x1Rad;
		double deltaY= y2Rad-y1Rad;
		
		double a= Math.pow(Math.sin(deltaX/2), 2) + (Math.cos(x1Rad) * Math.cos(x2Rad) * Math.pow(Math.sin(deltaY/2), 2));
		double c= 2 * Math.asin(Math.sqrt(a));
		double d= radiusOfEarth * c;
		
		d= Math.round(d * 1000.0) / 1000.0;
		
		return d;
		
	}
	
//-------------------------------------------------------------------------------

	public Flights [] addElement(Flights[] array, int size, Flights element) { //--------------> Method for adding to array without specified the length of array previously.
      
       if (size >= array.length) { //------------------------------> Check if the array needs to be resized.
           
           array = Arrays.copyOf(array, array.length + 1); //---------> Create a new array with size + 1.
       }

      
       array[size] = element; //------------------> Add the new element
       return array;
   }
	
//-------------------------------------------------------------------------------
	
	public Flights find(Flights flight) {
		
		for (int i=0; i<cap.length; i++) {
			
			if (cap[i].toCap.getCapital().equalsIgnoreCase(flight.toCap.getCapital())) {
				
				return cap[i];
			}
			
		}
		
		return null;
	}
	
//-------------------------------------------------------------------------------

	
}

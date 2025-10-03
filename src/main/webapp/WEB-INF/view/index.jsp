<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Hiển thị Hoc viên</title>
</head>
<body>
<BorderPane xmlns:fx="http://javafx.com/fxml"
            fx:controller="controller.StudentController">

    <top>
        <HBox spacing="10" alignment="CENTER">
            <TextField fx:id="txtName" promptText="Student Name"/>
            <TextField fx:id="txtTheory" promptText="Theory Score"/>
            <TextField fx:id="txtPractice" promptText="Practice Score"/>
            <Button text="Add" onAction="#handleAdd"/>
            <Button text="Edit" onAction="#handleEdit"/>
            <Button text="Delete" onAction="#handleDelete"/>
            <TextField fx:id="txtSearch" promptText="Search by name"/>
            <Button text="Search" onAction="#handleSearch"/>
        </HBox>
    </top>

    <center>
        <TableView fx:id="studentTable">
            <columns>
                <TableColumn text="ID" fx:id="colId"/>
                <TableColumn text="Name" fx:id="colName"/>
                <TableColumn text="Theory" fx:id="colTheory"/>
                <TableColumn text="Practice" fx:id="colPractice"/>
                <TableColumn text="Evaluation" fx:id="colEval"/>
            </columns>
        </TableView>
    </center>
</BorderPane>

</body>
</html>
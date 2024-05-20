// Aufruf der Funktion bei jedem Laden
$( document ).ready(function() {
	// Liste der Studenten anfragen
	$.getJSON("/api/students").done(handleStudentlistReply);
	
	$("#filterButton").click(function() {
        applyFilter();
    });
    
    $("#deleteButton").click(function() {
        removeEventListener();
    });
    
    // Event-Listener für Tastatureingabe im Filterfeld
    $("#StudentenSuche").keypress(function(event) {
        // Überprüfen, ob die gedrückte Taste die Eingabetaste ist (keyCode 13)
        if (event.keyCode === 13) {
            applyFilter(); // Filter anwenden, wenn Enter gedrückt wird
        }
    });
    
    // Fügt einen Studenten mit dem Button hinzu
    $("#createStudentButton").click(function() {
        createStudent();
    });
    
    // Aktualisiert die Liste mit einem Button
    $("#refreshButton").click(function() { 
        $.getJSON("/api/students").done(handleStudentlistReply);
    });
    
});

// Leert die Tabelle und fügt Studenten hinzu
function handleStudentlistReply(students) {
	$("#tblStudentenliste tbody").empty();
	
	for (let student of students) {
		addStudentToList(student);
	}
}

// Hinzufügen der einzelnen Studenten auf neue Zeilen der Tabelle
function addStudentToList(student) {
	var link = "javascript:showStudentDetails("+student["matrikelnr"]+")";
	var link_prof = "javascript:showProfDetails("+student["prof"].persNr+")";
	
	/*$("#tblStudentenliste tbody").append("<tr><td><a href='" + link + "'>" + student['name'] + " " + "</a></td>"
	 + "<td><a href='" + link_prof + "'>" + student['matrikelnr'] + "</a></td>" 
	 + "</td></tr>" + "<br>");*/
	 
	 $("#tblStudentenliste tbody").append("<tr><td><a href='" + link + "'>" + student['name'] + " " + "</a></td>"
     + "<td><a class='tooltip' href='" + link_prof + "'>" + student['matrikelnr'] + "<span class='tooltiptext'>Für Betreuer Infos klicken</span></a></td>" 
     + "</td></tr>" + "<br>");

  // Leere die Zellen in "Studierenden Informationen"
    $("#lblStudDetailVorname").text("");
    $("#lblStudDetailNachname").text("");
    $("#lblStudDetailMatrikelnr").text("");
    $("#lblStudDetailStudienrichtung").text("");
    $("#lblStudDetailStandort").text("");
    $("#lblStudDetailEmail").text("");
    $("#lblBetreuer").text("");

}

// Fügt einzelne Eigenschaften in die Zeilen "Studierenden Informationen" hinzu
function handleStudentDetailReply(student) {
    if (student) {
		let name = (student['name']).split(" ")
        $("#lblStudDetailVorname").text(name[0]);
        $("#lblStudDetailNachname").text(name[1]);
        $("#lblStudDetailMatrikelnr").text(student['matrikelnr']);
        $("#lblStudDetailStudienrichtung").text(student['studienrichtung']);
        $("#lblStudDetailStandort").text(student['standort']);
        $("#lblStudDetailEmail").text(student['email']);
        $("#lblBetreuer").text(student['prof'].name);
    } else {
        // Leere die Zellen in "Studierenden Informationen", wenn keine Informationen vorliegen
        $("#lblStudDetailVorname").text("");
        $("#lblStudDetailNachname").text("");
        $("#lblStudDetailMatrikelnr").text("");
        $("#lblStudDetailStudienrichtung").text("");
        $("#lblStudDetailStandort").text("");
        $("#lblStudDetailEmail").text("");
        $("#lblBetreuer").text("");
    }
}

// Holt Professoreninformationen und öffnet ein neues Fenster
function handleProfDetailReply(prof) {
    let name = (prof['name']).split(" ");
    let content = `
        <html>
        <head>
            <title>Betreuer Details</title>
            <link rel="stylesheet" type="text/css" href="css/main.css">
        </head>
        <body class="popup-container">
            <div class="popup-content">
                <h2 class="popup-header">Betreuer Details</h2>
                <table class="popup-table">
                    <tr>
                        <td class="popup-label">Vorname:</td>
                        <td class="popup-value">${name[0]}</td>
                    </tr>
                    <tr>
                        <td class="popup-label">Nachname:</td>
                        <td class="popup-value">${name[1]}</td>
                    </tr>
                    <tr>
                        <td class="popup-label">Pers-Nr:</td>
                        <td class="popup-value">${prof['persNr']}</td>
                    </tr>
                    <tr>
                        <td class="popup-label">Modul:</td>
                        <td class="popup-value">${prof['modul']}</td>
                    </tr>
                    <tr>
                        <td class="popup-label">E-Mail:</td>
                        <td class="popup-value">${prof['email']}</td>
                    </tr>
                </table>
            </div>
        </body>
        </html>`;
    var newWindow = window.open("", "_blank", "width=600,height=400");
    newWindow.document.write(content);
    newWindow.document.title = "Betreuer Details";
}

// Holt Studenten anhand der Matrikelnummer aus der API
function showStudentDetails(matrikelnr) {
	$.getJSON("/api/student/"+matrikelnr).done(handleStudentDetailReply);
}

// Holt Professoren anhand der Personalnummer aus der API
function showProfDetails(persNr) {
	$.getJSON("/api/professor/"+persNr).done(handleProfDetailReply);
}

// Filtert die Liste nach dem Namen des Studenten
function applyFilter() {
    let filter = $("#StudentenSuche").val();
    $.getJSON("/api/students", {"name": filter}).done(handleStudentlistReply);
    $.getJSON("/api/students", {"studienrichtung": filter}).done(handleStudentlistReply);
}

// Löscht die Eingabe im Textfeld
function removeFilter() {
    $('#StudentenSuche').val(''); // Leere das Filterfeld
    applyFilter(); // Rufe die Funktion applyFilter() auf, um die Liste ohne Filter zu aktualisieren
}

    $("#deleteButton").click(function() {
        removeFilter(); // Ändere den Aufruf auf removeFilter(), um den Filter zu löschen
    });
    
// Funktion zum Erstellen eines neuen Studenten
/*function createStudent() {
    let student = {
        name: $("#lblVorNachname").val(),
        studienrichtung: $("#lblStudienrichtung").val(),
        standort: $("#lblStandort").val(),
        email: $("#lblEmail").val(),
    };
    
    // Erstellt einen neuen Studenten anhand der Daten von "student" mit POST
    // Zeigt entsprechend eine Meldung falls erfolgreich oder nicht
    $.ajax({
        url: "/api/student/",
        type: "POST",
        contentType: "application/json",
        data: JSON.stringify(student),
        success: function(response) {
            alert("Student erfolgreich hinzugefügt!");
            // Aktualisiere die Liste der Studenten
            $.getJSON("/api/students").done(handleStudentlistReply);
            // Leere das Formular
            $("#newStudentForm")[0].reset();
        },
        error: function(xhr, status, error) {
            alert("Fehler beim Hinzufügen des Studenten: " + error);
        }
    });
}*/
function createStudent() {
    let student = {
        name: $("#lblVorNachname").val(),
        studienrichtung: $("#lblStudienrichtung").val(),
        standort: $("#lblStandort").val(),
        email: $("#lblEmail").val(),
    };

    // Erstellt einen neuen Studenten anhand der Daten von "student" mit POST
    // Zeigt entsprechend eine Meldung falls erfolgreich oder nicht
    $.ajax({
        url: "/api/student/",
        type: "POST",
        contentType: "application/json",
        data: JSON.stringify(student),
        success: function(response) {
			// Gibt die Meldung "erfolgreich" nur zurück, wenn der Student in die Datenbank gespeichert wurde
            if (response) {
                alert("Student erfolgreich hinzugefügt!");
                // Aktualisiere die Liste der Studenten
                $.getJSON("/api/students").done(handleStudentlistReply);
                // Leere das Formular
                $("#newStudentForm")[0].reset();
            } else {
                alert("Fehler beim Hinzufügen des Studenten: Keine gültige Antwort vom Server");
            }
        }
    });
}

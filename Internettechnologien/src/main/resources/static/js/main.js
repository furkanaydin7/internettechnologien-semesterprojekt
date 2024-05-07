$( document ).ready(function() {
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
    
});

function handleStudentlistReply(students) {
	$("#tblStudentenliste tbody").empty();
	
	for (let student of students) {
		addStudentToList(student);
	}
}

function addStudentToList(student) {
	var link = "javascript:showStudentDetails("+student["matrikelnr"]+")";
	
	$("#tblStudentenliste tbody").append("<tr><td><a href='" + link + "'>" + student['name'] + " " + "</a></td>"
	 +"<td>" + student['matrikelnr'] +"<td>" + student['email'] + "<td>" + student['studienrichtung'] + "</td>" + "</td></tr>" + "<br>");

  // Leere die Zellen in "Studierenden Informationen"
    $("#lblStudDetailVorname").text("");
    //$("#lblStudDetailNachname").text("");
    $("#lblStudDetailMatrikelnr").text("");
    $("#lblStudDetailStudienrichtung").text("");
    $("#lblStudDetailEmail").text("");

}

function handleStudentDetailReply(student) {
    if (student) {
		let name = (student['name']).split(" ")
        $("#lblStudDetailVorname").text(name[0]);
        $("#lblStudDetailNachname").text(name[1]);
        $("#lblStudDetailMatrikelnr").text(student['matrikelnr']);
        $("#lblStudDetailStudienrichtung").text(student['studienrichtung']);
        $("#lblStudDetailEmail").text(student['email']);
    } else {
        // Leere die Zellen in "Studierenden Informationen", wenn keine Informationen vorliegen
        $("#lblStudDetailVorname").text("");
        //$("#lblStudDetailNachname").text("");
        $("#lblStudDetailMatrikelnr").text("");
        $("#lblStudDetailStudienrichtung").text("");
        $("#lblStudDetailEmail").text("");
    }
}

function showStudentDetails(matrikelnr) {
	$.getJSON("/api/student/"+matrikelnr).done(handleStudentDetailReply);
}

$("#refreshButton").click(function() { 
	$.getJSON("/api/students").done(handleStudentlistReply);
})

function applyFilter() {
    let filter = $('#StudentenSuche').val();
    $.getJSON("/api/students", {"name": filter}).done(handleStudentlistReply);
}


function removeFilter() {
    $('#StudentenSuche').val(''); // Leere das Filterfeld
    applyFilter(); // Rufe die Funktion applyFilter() auf, um die Liste ohne Filter zu aktualisieren
}

    $("#deleteButton").click(function() {
        removeFilter(); // Ändere den Aufruf auf removeFilter(), um den Filter zu löschen
    });
    
    


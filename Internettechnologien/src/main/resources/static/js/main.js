$( document ).ready(function() {
	$.getJSON("/api/students").done(handleStudentlistReply);
	
	$("#filterButton").click(function() {
        applyFilter();
    });
    
    $("#deleteButton").click(function() {
        removeEventListener();
    });
    
    // Event-Listener für Tastatureingabe im Filterfeld
    $("#KundenSuche").keypress(function(event) {
        // Überprüfen, ob die gedrückte Taste die Eingabetaste ist (keyCode 13)
        if (event.keyCode === 13) {
            applyFilter(); // Filter anwenden, wenn Enter gedrückt wird
        }
    });
    
});

function handleStudentlistReply(students) {
	$("#tblKundenliste tbody").empty();
	
	for (let student of students) {
		addStudentToList(student);
	}
}

function addStudentToList(student) {
	var link = "javascript:showStudentDetails("+student["matrikelnr"]+")";
	
	$("#tblKundenliste tbody").append("<tr><td><a href='" + link + "'>" + student['name'] + " " + "</a></td>"
	 +"<td>" + student['matrikelnr'] +"<td>" + student['email'] + "<td>" + student['studienrichtung'] + "</td>" + "</td></tr>" + "<br>");

  // Leere die Zellen in "Studierenden Informationen"
    $("#lblKndDetailVorname").text("");
    $("#lblKndDetailNachname").text("");
    $("#lblKndDetailStudienrichtung").text("");
    $("#lblKndDetailEmail").text("");
    $("#lblKndDetailId").text("");

}

function handleStudentDetailReply(student) {
    if (student) {
        $("#lblKndDetailVorname").text(student['firstname']);
        $("#lblKndDetailNachname").text(student['lastname']);
        $("#lblKndDetailStudiengang").text(student['studiengang']);
        $("#lblKndDetailEmail").text(student['email']);
        $("#lblKndDetailId").text(student['id']);
    } else {
        // Leere die Zellen in "Studierenden Informationen", wenn keine Informationen vorliegen
        $("#lblKndDetailVorname").text("");
        $("#lblKndDetailNachname").text("");
        $("#lblKndDetailStudiengang").text("");
        $("#lblKndDetailEmail").text("");
        $("#lblKndDetailId").text("");
    }
}

function showStudentDetails(id) {
	$.getJSON("/api/students"+id).done(handleStudentDetailReply);
}

$("#refreshButton").click(function() { 
	$.getJSON("http://fhnw.i.schaaf.es:40080/api/students").done(handleStudentlistReply);
})

function applyFilter() {
    let filter = $('#KundenSuche').val();
    $.getJSON("http://fhnw.i.schaaf.es:40080/api/students", {"filter": filter}).done(handleStudentlistReply);
}


function removeFilter() {
    $('#KundenSuche').val(''); // Leere das Filterfeld
    applyFilter(); // Rufe die Funktion applyFilter() auf, um die Liste ohne Filter zu aktualisieren
}

    $("#deleteButton").click(function() {
        removeFilter(); // Ändere den Aufruf auf removeFilter(), um den Filter zu löschen
    });
    
    


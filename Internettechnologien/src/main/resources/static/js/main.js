$( document ).ready(function() {
	$.getJSON("http://fhnw.i.schaaf.es:40080/api/customers").done(handleCustomerlistReply);
	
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

function handleCustomerlistReply(kunden) {
	$("#tblKundenliste tbody").empty();
	
	for (let kunde of kunden) {
		addCustomerToList(kunde);
	}
}

/*function addCustomerToList(kunde) {
	$("#tblKundenliste tbody").append("<tr><td>" + kunde['firstname'] + " " + kunde['lastname'] + "</td>"
	+ "<td>" + kunde['email'] + "</td></tr>" + "<br>");
}*/

function addCustomerToList(customer) {
	var link = "javascript:showCustomerDetails("+customer["id"]+")";
	
	$("#tblKundenliste tbody").append("<tr><td><a href='" + link + "'>" + customer['firstname'] + " " + customer['lastname'] + "</a></td>"
	 +"<td>" + customer['email'] + "<td>" + customer['studiengang'] + "</td>" + "</td></tr>" + "<br>");

  // Leere die Zellen in "Studierenden Informationen"
    $("#lblKndDetailVorname").text("");
    $("#lblKndDetailNachname").text("");
    $("#lblKndDetailStudiengang").text("");
    $("#lblKndDetailEmail").text("");
    $("#lblKndDetailId").text("");

}

function handleCustomerDetailReply(customer) {
    if (customer) {
        $("#lblKndDetailVorname").text(customer['firstname']);
        $("#lblKndDetailNachname").text(customer['lastname']);
        $("#lblKndDetailStudiengang").text(customer['studiengang']);
        $("#lblKndDetailEmail").text(customer['email']);
        $("#lblKndDetailId").text(customer['id']);
    } else {
        // Leere die Zellen in "Studierenden Informationen", wenn keine Informationen vorliegen
        $("#lblKndDetailVorname").text("");
        $("#lblKndDetailNachname").text("");
        $("#lblKndDetailStudiengang").text("");
        $("#lblKndDetailEmail").text("");
        $("#lblKndDetailId").text("");
    }
}

function showCustomerDetails(id) {
	$.getJSON("http://fhnw.i.schaaf.es:40080/api/customer/"+id).done(handleCustomerDetailReply);
}

$("#refreshButton").click(function() { 
	$.getJSON("http://fhnw.i.schaaf.es:40080/api/customers").done(handleCustomerlistReply);
})

function applyFilter() {
    let filter = $('#KundenSuche').val();
    $.getJSON("http://fhnw.i.schaaf.es:40080/api/customers", {"filter": filter}).done(handleCustomerlistReply);
}


function removeFilter() {
    $('#KundenSuche').val(''); // Leere das Filterfeld
    applyFilter(); // Rufe die Funktion applyFilter() auf, um die Liste ohne Filter zu aktualisieren
}

    $("#deleteButton").click(function() {
        removeFilter(); // Ändere den Aufruf auf removeFilter(), um den Filter zu löschen
    });
    
    


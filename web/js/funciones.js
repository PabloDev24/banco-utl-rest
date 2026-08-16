
//Variable global
let obj = [];


//Cargar los datos de la api al iniciar la pagina
document.addEventListener("DOMContentLoaded", function () {
    cargarDatos();
    actualizarTabla();
});


function cargarDatos() {
    //Declaramos la url donde consumimos el servicio
    let path = 'http://localhost:8080/bancoutl/api/cuentaNueva/getAll';

    let requestOptions = {
        method: 'GET',
        redirect: 'follow'
    };



    fetch(path, requestOptions)
            .then(response => response.json())
            .then(data => {
                console.log("Datos recibidos de la API: ", data);
                if (!data.error) {
                    obj = data; //Guardamos los datos en la variable global
                    actualizarTabla(); // Actualizamos la tabla
                    console.log("Los datos cargados son : ",obj)
                }
                    console.log("Hubo un error, los datos que cargan son : ",obj)

            })
                        .catch(error => console.error('Error al cargar datos : ', error));

}


function actualizarTabla() {
//Declaramos la variable del cuarpo de la tabla
// Seleccionamos directamente el tbody del DOM
    let cuerpoTabla = "";
    obj.forEach((elemento) => {


       let contenido = `
            <tr onclick="selectElemento(${obj.indexOf(elemento)});">
                <td>${elemento.cliente}</td>
                <td>${elemento.noCuenta}</td>
                <td>${elemento.saldoFavor || '0.00'}</td> 
                <td>${elemento.saldoContra || '0.00'}</td>
            </tr>`;    //Nota : Se manejan los valores nulos con " || '0.00'"
            cuerpoTabla += contenido;

    });
    document.getElementById("tb-Saldo").innerHTML = cuerpoTabla;

}


function save() {
    let nombre = document.getElementById("txtNombre").value;
    let apellidoP = document.getElementById("txtApP").value;
    let apellidoM = document.getElementById("txtApM").value;
    let ce = document.getElementById("txtCE").value;
    let tel = document.getElementById("txtTel").value;
    let cliente = {nombre: nombre, apellidop: apellidoP, apellidom: apellidoM, email: ce, telefono: tel};
    //alert(JSON.stringify(cliente));


    let cta = document.getElementById("txtCuenta").value;
    let sucursal = document.getElementById("txtSucursal").value;
    let cuenta = {numCuenta: cta, sucursal: sucursal, cliente: cliente};
    // alert(JSON.stringify(cuenta));

    let monto = document.getElementById("txtMonto").value;
    let deposito = {monto: monto, cuenta: cuenta};
    // alert(JSON.stringify(deposito));

    let parametros = {datos: JSON.stringify(deposito)};
    let ruta = "http://localhost:8080/bancoutl/api/cuentaNueva/insert";

    //Se invoca en una peticion asincrona el servicio para insertar
    fetch(ruta,
            {
                method: "POST",
                headers: {

                    'Content-Type': 'application/x-www-form-urlencoded;charset=UTF-8'// ESTE ME PERMITE ENVIAR TEXTO TIPO JSON
                },
                body: new URLSearchParams(parametros)
            }).then(response => response.json())
            .then(response => {
                alert(JSON.stringify(response));
                if (response.error)
                {
//            Swal.fire({
//                icon: "error",
//                title: "Woow...",
//                text: response.error
//            });
                    alert(response.error);
                } else
                {
//              Swal.fire({
//                icon: "success",
//                title: "Creación de cuenta Exitosa",
//                text: JSON.stringify(response)
//            });  
                    cargarDatos();
                    limpiarCampos();
                }
                alert(JSON.stringify(response));

            });
}






//Funcion de limpiar campos
function limpiarCampos() {
    document.getElementById('txtNombre').value = '';
    document.getElementById('txtApP').value = '';
    document.getElementById('txtApM').value = '';
    document.getElementById('txtCE').value = '';
    document.getElementById('txtTel').value = '';
    document.getElementById('txtCuenta').value = '';
    document.getElementById('txtSucursal').value = '';
    document.getElementById('txtMonto').value = '';
}

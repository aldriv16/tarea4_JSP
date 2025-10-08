<%-- 
    Document   : estudiantes
    Created on : 5/10/2025, 10:14:06 a. m.
    Author     : Aldriv
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import ="modelo.tipos_sangre" %>
<%@page import="java.util.HashMap" %>
<%@page import="javax.swing.table.DefaultTableModel" %>
<%@page import="modelo.Estudiantes" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Estudiantes</title>
         <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
         <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css">
    </head>
    <body class="bg-dark text-white">
           <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
  <div class="container-fluid">
    <a class="navbar-brand" href="#">Institucion</a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNavDropdown" aria-controls="navbarNavDropdown" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="navbarNavDropdown">
      <ul class="navbar-nav">
        <li class="nav-item">
          <a class="nav-link active" aria-current="page" href="index.html">Inicio</a>
        </li>
        <li class="nav-item dropdown">
          <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">
            Menu
          </a>
          <ul class="dropdown-menu">
            <li><a class="dropdown-item" href="estudiantes.jsp">Estudiantes</a></li>                       
          </ul>
        </li>
      </ul>
    </div>
  </div>
</nav>
         <h1>Formulario Estudiantes</h1>
          <button type="button" class="btn btn-info btn-lg" data-toggle="modal" data-target="#modal_estudiante" onclick="limpiar()">Nuevo</button>
        <div class="container">
            
        <div class="modal fade" id="modal_estudiante" role="dialog">
    <div class="modal-dialog">
    
      <!-- Modal content-->
      <div class="modal-content">
        
        <div class="modal-body">
          <form action="sr_estudiantes" method="post" class="row g-3 needs-validation" novalidate>
             <div class="col-md-6">
           <label for="lbl_id" class="form-label">ID</label>
           <input type="text" class="form-control" id="txt_id" name="txt_id" placeholder="Ej: ID:0" value="0" readonly>
           </div>
             <div class="col-md-6">
           <label for="lbl_carne" class="form-label">Carne</label>
           <input type="text" class="form-control" id="txt_carne" name="txt_carne" placeholder="Ej: E001" pattern="[E]{1}[0-9]{3}" required>
             </div>
             <div class="col-md-4">
           <label for="lbl_nombres" class="form-label">Nombres</label>
           <input type="text" class="form-control" id="txt_nombres" name="txt_nombres" placeholder="Ej: Nombre1 Nombre2" required>
             </div>
             <div class="col-md-4">
           <label for="lbl_apellidos" class="form-label">Apellidos</label>
           <input type="text" class="form-control" id="txt_apellidos" name="txt_apellidos" placeholder="Ej: Apellido1 Apellido2" required>
             </div>
             <div class="col-md-4">
           <label for="lbl_direccion" class="form-label">Direccion</label>
           <input type="text" class="form-control" id="txt_direccion" name="txt_direccion" placeholder="Ej: #casa calle ave." required>
             </div>
             <div class="col-md-4">
           <label for="lbl_telefono" class="form-label">Telefono</label>
           <input type="number" class="form-control" id="txt_telefono" name="txt_telefono" placeholder="Ej: 55554444" required>
             </div>
                <div class="col-md-4">
           <label for="lbl_correo" class="form-label">Correo</label>
           <input type="email" class="form-control" id="txt_correo" name="txt_correo" placeholder="Ej: ejemplo@gmail.com" required>
             </div>
             <div class="col-md-4">
           <label for="lbl_sangre" class="form-label">Sangre</label>
           <select class="form-select" aria-label="Default select example" id="drop_sangre" name="drop_sangre" required>
             <option selected disabled value="">Elige tipo de sangre</option>
           <%
             tipos_sangre tipo_sangre = new tipos_sangre();
             HashMap<String,String> drop = tipo_sangre.leer();
             for(String i:drop.keySet()){
               out.println("<option value='"+ i +"'>"+ drop.get(i)+"</option>");
               }
          
           %> 
             
             
            </select>
             </div>
                
                
             <div class="col-md-4">
           <label for="lbl_fn" class="form-label">Fecha Nacimiento</label>
           <input type="date" class="form-control" id="txt_fn" name="txt_fn" placeholder="Ej: YYYY-MM-dd" required>
             </div>
          
             
             
            </select>
             </div>--%>
              <div class="col-md-12">
           <button  class="btn btn-primary btn-lg" id="btn_crear" name="btn_crear" value="crear"><i class="bi bi-floppy-fill"></i> Crear</button>
           <button  class="btn btn-success btn-lg" id="btn_actualizar" name="btn_actualizar" value="actualizar"><i class="bi bi-pencil-fill"></i> Actualizar</button>
           <button class="btn btn-danger btn-lg" id="btn_borrar" name="btn_borrar" value="borrar" onclick="if(!confirm('¿Desea eliminar?')) return false;"><i class="bi bi-trash3-fill"></i> Borrar</button>
              </div> 
         </form>
        </div>
        <div class="modal-footer">
          <button type="button" class="btn btn-default" data-dismiss="modal">Cerrar</button>
        </div>
      </div>
      
    </div>
  </div>
        <div class="table-responsive">
                <table class="table table-hover table-dark">
                    <thead>
                        <tr>                            
                            <th>Carne</th>
                            <th>Nombres</th>
                            <th>Apellidos</th>
                            <th>Direccion</th>
                            <th>Telefono</th>
                            <th>Correo Electronico</th>
                            <th>ID Tipo de Sangre</th>
                            <th>Fecha Nacimiento</th>
                        </tr>    
                    </thead>
                    <tbody id="tbl_estudiantes">
                       <% 
                        Estudiantes estudiantes = new Estudiantes();
                        DefaultTableModel tabla = new DefaultTableModel();
                        tabla = estudiantes.leer();
                        for(int t=0;t<tabla.getRowCount();t++){
                                 out.println("<tr data-id="+ tabla.getValueAt(t, 0) +" data-idp="+ tabla.getValueAt(t, 7) +" >");
                                 
                                 out.println("<td>"+ tabla.getValueAt(t, 1) +"</td>");
                                 out.println("<td>"+ tabla.getValueAt(t, 2) +"</td>");
                                 out.println("<td>"+ tabla.getValueAt(t, 3) +"</td>");
                                 out.println("<td>"+ tabla.getValueAt(t, 4) +"</td>");
                                 out.println("<td>"+ tabla.getValueAt(t, 5) +"</td>");
                                 out.println("<td>"+ tabla.getValueAt(t, 6) +"</td>");
                                 out.println("<td>"+ tabla.getValueAt(t, 7) +"</td>");
                                 out.println("<td>"+ tabla.getValueAt(t, 8) +"</td>");
                                 out.println("</tr>");    
                            }
                        
                        %>
                    </tbody>
  
                </table>
            </div>
           <script>
            // Example starter JavaScript for disabling form submissions if there are invalid fields
(() => {
  'use strict'

  // Fetch all the forms we want to apply custom Bootstrap validation styles to
  const forms = document.querySelectorAll('.needs-validation')

  // Loop over them and prevent submission
  Array.from(forms).forEach(form => {
    form.addEventListener('submit', event => {
      if (!form.checkValidity()) {
        event.preventDefault()
        event.stopPropagation()
      }

      form.classList.add('was-validated')
    }, false)
  })
})()
            
        </script>         
                    
        
         <script src="https://code.jquery.com/jquery-3.7.1.slim.min.js" integrity="sha256-kmHvs0B+OpCW5GVHUNjv9rOmY0IvSIRcf7zGUDTDQM8=" crossorigin="anonymous"></script>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
       <script>
            function limpiar(){
               $("#txt_id").val(0);
               $("#drop_sangre").val('');
               $("#txt_carne").val('');
               $("#txt_nombres").val('');
               $("#txt_apellidos").val('');
               $("#txt_direccion").val('');
               $("#txt_telefono").val('');
               $("#txt_correo").val('');
               $("#txt_fn").val(1); 
            }
            $('#tbl_estudiantes').on('click','tr td',function(evt){
               var target,id,carne,nombres,apellidos,direccion,telefono,correo,id_s,nacimiento;
               target = $(event.target);
               id = target.parent().data('id');
               carne = target.parent("tr").find("td").eq(0).html();
               nombres= target.parent("tr").find("td").eq(1).html();
               apellidos= target.parent("tr").find("td").eq(2).html();
               direccion= target.parent("tr").find("td").eq(3).html();
               telefono = target.parent("tr").find("td").eq(4).html();
               correo = target.parent("tr").find("td").eq(5).html();
               id_s = target.parent("tr").find("td").eq(6).html();
               nacimiento = target.parent("tr").find("td").eq(7).html();
               
               
               $("#txt_id").val(id);
               $("#drop_sangre").val(id_s);
               $("#txt_carne").val(carne);
               $("#txt_nombres").val(nombres);
               $("#txt_apellidos").val(apellidos);
               $("#txt_direccion").val(direccion);
               $("#txt_telefono").val(telefono);
               $("#txt_correo").val(correo);
               $("#txt_fn").val(nacimiento);
               $("#modal_estudiante").modal('show');
            });
        </script>
    </body>
</html>

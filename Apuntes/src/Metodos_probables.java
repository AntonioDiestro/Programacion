/*
Aumentar tamaño array

 private void aumentarClientes(){
        Cliente [] clientesAux = new Cliente[this.clientesRegistrados.length * 2];
        for(int i = 0; i < this.contadorClientes; i++){
            clientesAux[i] = this.clientesRegistrados[i];
        }
        this.clientesRegistrados = clientesAux;
    }

 Registrar cliente

Int registrado = .registrar(Parametros constructor);
IO.println("Registrado: " + registrado)

Pelicula pelicula = new Pelicula(Parametros constructor);
V1.registrarPelicula(pelicula);

 public boolean registrar(Cliente cliente) {
         boolean registrado = false;
         if(cliente != null) {
             int index = buscarClienteDni(cliente);
             if(index == -1) {
                 //Comprobar tamaña del array o aumentar dimension
                 if(this.contadorClientes == this.clientesRegistrados.length) {
                     this.aumentarClientes();
                 }//Registrar si hay espacio
                 this.clientesRegistrados[this.contadorClientes] = cliente;
                 this.contadorClientes++;
                 registrado = true;
             }
         }
         return registrado;
     }

     private int buscarClienteDni(Cliente cliente) {
         int index = -1;
         if( this.contadorClientes > 0 ) {
             for (int i = 0; i < this.contadorClientes; i++) {
                 if(this.clientesRegistrados[i].getDni().equalsIgnoreCase(cliente.getDni())) {
                     index = i;
                     break;
                 }
             }
         }
         return index;
     }

      public boolean bajaCliente(Cliente cliente) {
             boolean estado = false;
             if (cliente != null) {
                 int index = this.buscarClienteDni(cliente);
                 if(index != -1) {
                     //Comprobar si tiene peliculas alquilas
                     if(this.clientesRegistrados[index].tienePeliculasAlquiladas() == false) {
                         this.clientesRegistrados[index].setFechaBaja(LocalDate.now());
                         estado = true;
                     }
                 }
             }
             return estado;
         }
         */

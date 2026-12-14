void main() {

    Astros[] Universo = new Astros[10];

    Planetas tierra = new Planetas(6.4e6, 24600,true, 25,9.8,1,365,5.98e24);
    Universo[0] = tierra;

    Satelites luna = new Satelites(1.734e6,28, "tierra",0,1.7,300000,28,7.35e22);
    Universo[1] = luna;

    for(int i = 0; i < Universo.length; i++){
        if(Universo[i] != null){
            IO.println(Universo[i].muestra());
        }
    }
}



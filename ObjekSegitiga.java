public class ObjekSegitiga{
    double alas;
    double tinggi;
    double sisi;
    
    ObjekSegitiga(){
        alas = 1;
        tinggi = 1;
        sisi = 1;
    }
    ObjekSegitiga(double newAlas, double newTinggi, double newSisi){
        alas = newAlas;
        tinggi = newTinggi;
        sisi = newSisi;
    }
    
    double getLuas(){
        return (alas*tinggi)/2;
    }
    
    double getKeliling(){
        return sisi+sisi+sisi;
    }
    
    void setAlas(double newAlas){
        alas = newAlas;
    }
    
    void setTinggi(double newTinggi){
        tinggi = newTinggi;
    }
    
    void setSisi(double newSisi){
        sisi = newSisi;
    }
}
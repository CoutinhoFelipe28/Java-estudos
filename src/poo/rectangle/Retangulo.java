package poo.rectangle;

public class Retangulo {
    public double width;
    public double height;


    public double areaRetangulo(){
        double area = width * height;
        return area;
    }
    public double perimeter(){
        double p = 2*(width + height);
        return p;
    }
    public double diagonal(){
        double d = Math.sqrt((width * width)+ (height * height));
        return d;
    }}


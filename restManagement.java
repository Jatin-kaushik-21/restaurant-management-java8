import java.util.*;
import java.io.*;
class Restaurant{
    int id;
    String name;
    double rating;
    double deliveryTime;
    String city;
    Restaurant(int id, String name, double rating, double deliveryTime, String city){
        this.id=id;
        this.name=name;
        this.rating=rating;
        this.deliveryTime=deliveryTime;
        this.city=city;
    }
    public String toString(){
        return "ID="+id+
        "\nName="+name+
        "\nRating="+rating+
        "\nDelivery Time="+deliveryTime+
        "\nCity="+city;
    }
}
public class restManagement {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        TreeSet<Restaurant> rest= new TreeSet<>(Comparator.comparing((Restaurant res)->res.rating).reversed()
        .thenComparing(res-> res.deliveryTime)
        .thenComparing(res-> res.city)
        .thenComparing(res-> res.name)
        .thenComparing(res-> res.id));

       /* Comparator<Restaurant> rest= Comparator.comparing((Restaurant res)->res.rating).reversed()
        .thenComparing(res-> res.deliveryTime)
        .thenComparing(res-> res.city)
        .thenComparing(res-> res.name)
        .thenComparing(res-> res.id).reversed();
        
        TreeSet<Restaurant> restaurant= new TreeSet<>(rest);*/

        System.out.println("Enter number of restaurants.");
        int n=sc.nextInt();
        for(int i=0; i<n; i++){
            System.out.println("Enter details of Restaurant "+(i+1));
            System.out.println("Enter Id of the Restaurant");
            int id=sc.nextInt();
            sc.nextLine();

            System.out.println("Enter name of the Restaurant");
            String name=sc.nextLine();

            System.out.println("Enter rating of the Restaurant");
            System.out.println("Rating must between 0-5");
            double rating=sc.nextDouble();
            if(rating<0 || rating>5){
                System.out.println("Invalid rating");
                continue;
            }

            System.out.println("Enter Delivery Time");
            double deliveryTime=sc.nextDouble();
            sc.nextLine();

            System.out.println("Enter City");
            String city=sc.nextLine();

            Restaurant r= new Restaurant(id, name, rating, deliveryTime, city);
            rest.add(r);
        }
        for(Restaurant re: rest){
            System.out.println("__________________________________");
            System.out.println(re);
        }
        System.out.println("Restaurant have Rating>=4.5");
        for(Restaurant re: rest){
        if(re.rating>=4.5){
            
            System.out.println(re);
        }}
        if(rest.isEmpty()){
            System.out.println("No Data");
        }else{
            System.out.println("Best Restaurant is.");
            System.out.println(rest.first());
        }
        
    }
}
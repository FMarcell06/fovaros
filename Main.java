import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;

public class Main {
    public static void main(String[] args) {
        List<Fovaros> varosok = new ArrayList<>();
        try(Scanner scanner = new Scanner(new File("fovaros.csv"),"UTF-8")){
            scanner.nextLine();
            while (scanner.hasNextLine()){
                varosok.add(new Fovaros(scanner.nextLine()));
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }


        System.out.println("0) Összesen "+varosok.size() + " ország lett beolvasva.");
        Fovaros legtobb = varosok.getFirst();
        for(Fovaros elem:varosok){
            if(elem.getLakossag()>legtobb.getLakossag()){
                legtobb=elem;
            }
        }

        Fovaros masodikLegtobb = varosok.getFirst();
        for(Fovaros elem:varosok){
            if(elem.getLakossag()>masodikLegtobb.getLakossag()&&elem.getLakossag()<legtobb.getLakossag()){
                masodikLegtobb=elem;
            }
        }

        System.out.printf("1) Az ország ahol a legtöbben élnek: %s, %,d fő",legtobb.getNev(),legtobb.getLakossag());
        System.out.printf("  \n A második legnagyobb népesség: %s, %,d fő",masodikLegtobb.getNev(),masodikLegtobb.getLakossag());

        Fovaros bp = varosok.getFirst();
        for(Fovaros elem:varosok){
            if(elem.getFovaros().equals("Budapest")){
                bp = elem;
            }
        }

        final int bpLakossag = bp.getFovarosLakossag();
        List<Fovaros> kevesebbMintBPn = varosok.stream().filter(obj->obj.getFovarosLakossag()<bpLakossag).toList();
        System.out.println("\n2) Összesen " + kevesebbMintBPn.size() + " fővárosban élnek kevesebben, mint Budapesten");

        List<Fovaros> cBetusok = varosok.stream().filter(obj->obj.getRovidites().contains("C")).toList();
        List<String> cBetusRovid = cBetusok.stream().map(obj->obj.getRovidites()).sorted().toList();
        System.out.print("3) Országjel, amiben szerepel 'C'-betű:");
        for(String elem:cBetusRovid){
            System.out.printf(" %s,",elem);
        }
        System.out.printf("\b");

        int fo = 0;
        for(Fovaros elem:varosok){
            if(elem.getLakossag()<20000000){
                fo+=elem.getFovarosLakossag();
            }
        }

        System.out.printf("\n A 20 millió főnél kisebb országok fővárosainak össznépessége: %d fő",fo);

        TreeMap<Integer,Integer> nepesseg = new TreeMap<>();
        for(Fovaros elem:varosok){
            int alsoHatar = (elem.getFovarosLakossag() / 5000000) * 5000000;

            if(!nepesseg.containsKey(alsoHatar)){
                nepesseg.put(alsoHatar,1);
            }else{
                nepesseg.merge(alsoHatar,1,(a,b)->a+b);
            }
        }

        System.out.println("5) Fővárosok népesség szerint csoportosítva (5 millió fő):");
        for(var entry:nepesseg.entrySet()){
            int also = entry.getKey();
            int felso = also + 4999999;
            System.out.printf("%12s - %12s: %d\n",String.format("%,d",also),String.format("%,d",felso),entry.getValue());
        }


        List<Fovaros> nagyok = varosok.stream().filter(obj->obj.getLakossag()>200000000).toList();
        List<String> nagyokStr = nagyok.stream().map(obj->obj.toString()).toList();

        try{
            Files.write(Paths.get("nagyok.txt"),nagyokStr);
            System.out.println("6) Nagy népeségű országok a nagyok.txt fájlban!");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
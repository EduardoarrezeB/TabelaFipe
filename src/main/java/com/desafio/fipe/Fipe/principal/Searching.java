package com.desafio.fipe.Fipe.principal;


import com.desafio.fipe.Fipe.modelos.FipeBrandModels;
import com.desafio.fipe.Fipe.modelos.FipeDataFull;
import com.desafio.fipe.Fipe.modelos.FipeModelBrands;
import com.desafio.fipe.Fipe.modelos.FipeModelVehicleType;
import com.desafio.fipe.Fipe.services.ApiConsuming;
import com.desafio.fipe.Fipe.services.DataConverted;
import com.desafio.fipe.Fipe.services.Organize;

import java.util.List;
import java.util.Scanner;

public class Searching {
    private ApiConsuming consuming = new ApiConsuming();
    private Scanner asking = new Scanner(System.in);
    private DataConverted convert = new DataConverted();
    public Organize org = new Organize();

    private final String URL_ADRESS = "https://fipe.parallelum.com.br/api/v2/";

    public void showMenu() {
        System.out.println("What kind of vehicle do you want to search for?");
        System.out.println("1 - Cars\n2 - Motorcycles\n3 - Trucks");
        int model = asking.nextInt();
        asking.nextLine();

        String vhType = switch (model) {
            case 1 -> "cars";
            case 2 -> "motorcycles";
            case 3 -> "trucks";
            default -> {
                System.out.println("Invalid option!");
                yield null;
            }
        };

        if (vhType == null) return;

        String json = consuming.obterDados(URL_ADRESS + vhType + "/brands");
        List<FipeModelVehicleType> data = convert.gettingList(json, FipeModelVehicleType.class);

        org.cleanTerminal();
        data.forEach(d -> {
            System.out.println("Brand: " + d.brandName() + " --- Code: " + d.brandCode());
        });

        System.out.println("\nChoose a brand and type its code: \n");
        int brands = asking.nextInt();
        asking.nextLine();

        json = consuming.obterDados(URL_ADRESS + vhType + "/brands/" + brands + "/models/");
        List<FipeModelBrands> brandData = convert.gettingList(json, FipeModelBrands.class);

        org.cleanTerminal();
        brandData.forEach(bd -> {
            System.out.println("Model: " + bd.modelName() + " --- Code: " + bd.modelCode());
        });

        System.out.println("\nPick a model typing its code: \n");
        int modelB = asking.nextInt();
        asking.nextLine();

        json = consuming.obterDados(URL_ADRESS + vhType + "/brands/" + brands + "/models/" + modelB + "/years");
        List<FipeBrandModels> modelData = convert.gettingList(json, FipeBrandModels.class);

        org.cleanTerminal();
        modelData.forEach(modD -> {
            System.out.println("Type: " + modD.modelType() + " --- Code: " + modD.modelCode());
        });

        System.out.println("\nType a code: \n");
        String code = asking.nextLine();

        json = consuming.obterDados(URL_ADRESS + vhType + "/brands/" + brands + "/models/" + modelB + "/years/" + code);
        FipeDataFull fullData = convert.gettingData(json, FipeDataFull.class);

        org.cleanTerminal();
            System.out.println("Brand: " + fullData.brand()
                    + "\nModel: " + fullData.model()
                    + "\nYear: " + fullData.year()
                    + "\nFuel type: " + fullData.fuelType()
                    + "\nFipe code: " + fullData.fipeCode()
                    + "\nReference month: " + fullData.referenceMonth()
                    + "\nPrice (R$): " + fullData.price());
    }
}

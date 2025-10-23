package org.example;

import java.io.*;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Step1
{
    private static final List<String> names = Arrays.asList(
            "KOESTNER",
            "RUESSWURM",
            "DUERMUELLER",
            "JAEAESKELAEINEN",
            "GROSSSCHAEDL");

    private static final Map<String,String> umlaute = Map.of("AE", "Ä", "UE", "Ü", "OE", "Ö", "SS", "ß");

    public static void main(String[] args)
    {
        try (PrintStream out = new PrintStream(new FileOutputStream("outstep1")))
        {
            for (String name : names)
            {
                String nameMitUmlaut = name;
                for (Map.Entry<String, String> e : umlaute.entrySet())
                {
                    nameMitUmlaut = nameMitUmlaut.replace(e.getKey(), e.getValue());
                }
                out.printf("%s -> %s%n", name, nameMitUmlaut);
            }
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }
}
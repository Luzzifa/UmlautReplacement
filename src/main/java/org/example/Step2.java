package org.example;

import java.io.*;
import java.util.*;

public class Step2
{
    private final Map<String, String> umlaute = Map.of("AE", "Ä", "UE", "Ü", "OE", "Ö", "SS", "ß");
    private final String name;
    private List<String> result;

    public Step2(String name)
    {
        this.name = name;
    }

    private void process()
    {
        result = new ArrayList<>();
        result.add(name);

        for (Map.Entry<String,String> entry : umlaute.entrySet())
        {
            for (String current : result.toArray(new String[0]))
            {
                processWithUmlaut(current, entry.getKey(), entry.getValue(), 0);
            }
        }
    }

    private void processWithUmlaut(String current, String key, String value, int index)
    {
        int keyIndex = current.indexOf(key, index);
        if (keyIndex >= 0)
        {
            String addName = current.substring(0, keyIndex) + value + current.substring(keyIndex+2);
            result.add(addName);
            processWithUmlaut(addName, key, value, keyIndex + value.length());
            processWithUmlaut(current, key, value, keyIndex + key.length());
        }
    }

    public List<String> result()
    {
        if (result == null)
        {
            process();
        }
        return result;
    }

    public static void main(String[] args)
    {
        List<String> names = Arrays.asList(
                "KOESTNER",
                "RUESSWURM",
                "DUERMUELLER",
                "JAEAESKELAEINEN",
                "GROSSSCHAEDL");


        try (PrintStream out = new PrintStream(new FileOutputStream("outstep2")))
        {
            for (String name : names)
            {
                Step2 step = new Step2(name);
                step.process();

                out.printf("%s -> %s%n", name, String.join(",", step.result()));
            }
        } catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }
}
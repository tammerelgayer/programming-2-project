package game.engine.dataloader;

import game.engine.Role;
import game.engine.cards.Card;
import game.engine.cards.ConfusionCard;
import game.engine.cards.EnergyStealCard;
import game.engine.cards.ShieldCard;
import game.engine.cards.StartOverCard;
import game.engine.cards.SwapperCard;
import game.engine.cells.Cell;
import game.engine.cells.ContaminationSock;
import game.engine.cells.ConveyorBelt;
import game.engine.cells.DoorCell;
import game.engine.monsters.Dasher;
import game.engine.monsters.Dynamo;
import game.engine.monsters.Monster;
import game.engine.monsters.MultiTasker;
import game.engine.monsters.Schemer;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class DataLoader {

    public static final String CARDS_FILE_NAME = "cards.csv";
    public static final String CELLS_FILE_NAME = "cells.csv";
    public static final String MONSTERS_FILE_NAME = "monsters.csv";

    private DataLoader() {
    }

    public static ArrayList<Card> readCards() throws IOException {
        ArrayList<Card> cards = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(CARDS_FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\s*,\\s*");
                if (parts.length < 4) {
                    throw new IOException("Invalid CSV format in " + CARDS_FILE_NAME + ": " + line);
                }

                String type = parts[0].trim();
                String name = parts[1].trim();
                String description = parts[2].trim();
                int rarity = Integer.parseInt(parts[3].trim());

                switch (type) {
                    case "SwapperCard":
                        cards.add(new SwapperCard(name, description, rarity));
                        break;

                    case "EnergyStealCard":
                        if (parts.length != 5) {
                            throw new IOException("Invalid CSV format in " + CARDS_FILE_NAME + ": " + line);
                        }
                        cards.add(new EnergyStealCard(name, description, rarity, Integer.parseInt(parts[4].trim())));
                        break;

                    case "StartOverCard":
                        if (parts.length != 5) {
                            throw new IOException("Invalid CSV format in " + CARDS_FILE_NAME + ": " + line);
                        }
                        cards.add(new StartOverCard(name, description, rarity, Boolean.parseBoolean(parts[4].trim())));
                        break;

                    case "ConfusionCard":
                        if (parts.length != 5) {
                            throw new IOException("Invalid CSV format in " + CARDS_FILE_NAME + ": " + line);
                        }
                        cards.add(new ConfusionCard(name, description, rarity, Integer.parseInt(parts[4].trim())));
                        break;

                    case "ShieldCard":
                        cards.add(new ShieldCard(name, description, rarity));
                        break;

                    default:
                        throw new IOException("Unknown card type in " + CARDS_FILE_NAME + ": " + type);
                }
            }
        }

        return cards;
    }

    public static ArrayList<Cell> readCells() throws IOException {
        ArrayList<Cell> cells = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(CELLS_FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\s*,\\s*");

                if (parts.length == 3) {
                    String name = parts[0].trim();
                    Role role = Role.valueOf(parts[1].trim().toUpperCase());
                    int energy = Integer.parseInt(parts[2].trim());
                    cells.add(new DoorCell(name, role, energy));
                } else if (parts.length == 2) {
                    String name = parts[0].trim();
                    int effect = Integer.parseInt(parts[1].trim());

                    if (effect > 0) {
                        cells.add(new ConveyorBelt(name, effect));
                    } else if (effect < 0) {
                        cells.add(new ContaminationSock(name, effect));
                    } else {
                        throw new IOException("Invalid transport effect in " + CELLS_FILE_NAME + ": " + line);
                    }
                } else {
                    throw new IOException("Invalid CSV format in " + CELLS_FILE_NAME + ": " + line);
                }
            }
        }

        return cells;
    }

    public static ArrayList<Monster> readMonsters() throws IOException {
        ArrayList<Monster> monsters = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(MONSTERS_FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\s*,\\s*");
                if (parts.length != 5) {
                    throw new IOException("Invalid CSV format in " + MONSTERS_FILE_NAME + ": " + line);
                }

                String type = parts[0].trim();
                String name = parts[1].trim();
                String description = parts[2].trim();
                Role role = Role.valueOf(parts[3].trim().toUpperCase());
                int energy = Integer.parseInt(parts[4].trim());

                switch (type) {
                    case "Dasher":
                        monsters.add(new Dasher(name, description, role, energy));
                        break;

                    case "Dynamo":
                        monsters.add(new Dynamo(name, description, role, energy));
                        break;

                    case "MultiTasker":
                        monsters.add(new MultiTasker(name, description, role, energy));
                        break;

                    case "Schemer":
                        monsters.add(new Schemer(name, description, role, energy));
                        break;

                    default:
                        throw new IOException("Unknown monster type in " + MONSTERS_FILE_NAME + ": " + type);
                }
            }
        }

        return monsters;
    }
}
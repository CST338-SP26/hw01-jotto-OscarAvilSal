import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 * @author feng3302
 * @version 0.1.0
 * @Since 1/29/26
 **/
public class Jotto {
    /** static **/
    private static final boolean DEBUG = true;
    private static final int WORD_SIZE = 5;
    private String currentWord;
    private int score;
    private ArrayList<String> playGuesses;
    private ArrayList<String> playWords;
    private String filename;
    private ArrayList<String> wordList;

    /**functions**/
    public Jotto(string filename)
    {
        readWord();
    }
    public boolean pickWord()
    {
        if(wordList.isEmpty())
        {
            return false;
        }
        Random random = new Random();
        int rando = random.nextInt(wordList.size());
        currentWord = wordList.get(rando);

        if(playWords.contains(currentWord))
        {
            if(playWords.size() == wordList.size())
            {
                System.out.println("You've guessed them all!");
                return false;
            }
            return pickWord();
        }
        if(!playWords.contains(currentWord))
        {
            playWords.add(currentWord);
        }
        if(DEBUG)
        {
            System.out.println("Current word: "+ currentWord);
        }
        return true;
    }
    public String showWordList()
    {
        StringBuilder myList = new StringBuilder("Current word list\n");
        for(String word : wordList)
        {
            myList.append(word);
            myList.append("\n");
        }
        String ls = myList.toString();
        return ls;
    }
    public ArrayList<String> showPlayerGuesses();
    public void playerGuessScores(ArrayList<String> a);
    public void setCurrentWord(String a);
    public ArrayList<String> readWords()
    {
        try{
            File file = new File(filename);
            Scanner scan = new Scanner(file);
            while (scan.hasNextLine())
            {
                String word = scan.nextLine();
            }
            scan.close();
        }
        catch (FileNotFoundException e) {
            System.out.println("Couldn't open " + filename);
        }
        return wordlist;
    }
    public void play()
    {
        boolean gameon = true;
        Scanner scan = new Scanner(System.in);
        while(gameon)
        {
            String pick = scan.nextLine();
            switch (pick) {
                case "1", "one" -> {
                    if (pickWord()) {
                        score = guess();
                        System.out.println(score);
                    } else {
                        showPlayerGuesses();
                    }
                }
                case "2", "two" -> showWordList();
                case "3", "three" -> showPlayedWords();
                case "4", "four" -> showPlayerGuesses();
                case "zz" ->{
                    gameon = false;
                continue;}

                default -> {
                    System.out.println("I don't know what " + pick + "is.");
                    System.out.print("Press enter to continue");
                }
            }
            scan.nextLine();
        }
    }
    public int guess();
    public ArrayList<String> getPlayGuesses() {
        return playGuesses;
    }

    public String getCurrentWord() {
        return currentWord;
    }
    public int getLetterCount(String a);

    public String showPlayedWords()
    {
        StringBuilder pastWords = new StringBuilder();
        if(playWords.isEmpty()){
            pastwords.append()
        }
    }
    public boolean addPlayerGuess(String a);
    public void updateWordList();


}

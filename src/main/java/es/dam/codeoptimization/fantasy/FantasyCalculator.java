/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.dam.codeoptimization.fantasy;
import es.dam.codeoptimization.PlayerStats;

/**
 * THE CLASS YOU HAVE TO MODIFY
 * @author Your Name
 */
public class FantasyCalculator {

    // Method to calculate the points
    public static int calcP(PlayerStats s) {
        int result = 0; 
        int points = 0;
        
        int minutes = s.minutes;
        int goals = s.goals;
        int assists = s.assists;
        boolean yellowCard = s.yellowCard;
        boolean redCard = s.redCard;
        int saves = s.saves;
        int goalsAgainst = s.goalsAgainst;
        char matchResult = s.matchResult;
        String position = s.position;

        // --- GOALKEEPER LOGIC ---
        if (position.equals("PORTERO")) {
            final int POINTS_PLAYER_FEW_MINUTES=3;
            final int POINTS_PLAYED_FULL_GAME=5;
            if (hasPlayedUntilSixtyMins(minutes)) {
                result = result + POINTS_PLAYER_FEW_MINUTES;
            } else if (hasPlayedMoreThanSixtyMins(minutes)) {
                result = result + POINTS_PLAYED_FULL_GAME;
            }
            result = addGoalScore(goals, result);

            result = result + (assists * 6);

            // 1 point per save
            result = result + saves; 
            
            if (goalsAgainst == 0) {
                result = result + 5; 
            } else if (goalsAgainst == 1) {
                result = result + 3;
            } else if (goalsAgainst == 2) {
                result = result + 1;
            }

            result = calculateYellowCard(yellowCard, result); 
            result = calculateRedCard(redCard, result);
            
            result = calculteMatchResult(matchResult, result);
        } else if (position.equals("DEFENSA")) {
            if (hasPlayedUntilSixtyMins(minutes)) {
                result = result + 3;
            } else if (hasPlayedMoreThanSixtyMins(minutes)) {
                result = result + 5;
            }

            for (int i = 0; i < goals; i++) {
                result = result + 5;
            }

            result = result + (assists * 6);

            if (goalsAgainst == 0) {
                result = result + 5; 
            } else if (goalsAgainst == 1) {
                result = result + 3;
            } else if (goalsAgainst == 2) {
                result = result + 1;
            }

            result = calculateYellowCard(yellowCard, result);
            result = calculateRedCard(redCard, result);
            
            result = calculteMatchResult(matchResult, result);
            // --- MIDFIELDER LOGIC ---
        } else if (position.equals("MEDIO")) {
            if (hasPlayedUntilSixtyMins(minutes)) {
                result = result + 3;
            } else if (hasPlayedMoreThanSixtyMins(minutes)) {
                result = result + 5;
            }

            for (int i = 0; i < goals; i++) {
                result = result + 5;
            }

            result = result + (assists * 6);

            result = calculateYellowCard(yellowCard, result);
            result = calculateRedCard(redCard, result);
            
            result = calculteMatchResult(matchResult, result);
            // --- FORWARD LOGIC ---
        } else if (position.equals("DELANTERO")) {
            if (hasPlayedUntilSixtyMins(minutes)) {
                result = result + 3;
            } else if (hasPlayedMoreThanSixtyMins(minutes)) {
                result = result + 5;
            }

            for (int i = 0; i < goals; i++) {
                result = result + 6;
            }

            result = result + (assists * 5);

            result = calculateYellowCard(yellowCard, result);
            result = calculateRedCard(redCard, result);
            
            result = calculteMatchResult(matchResult, result);
        }

        return result;
    }

    private static int calculteMatchResult(char matchResult, int fantasyPoints) {
        if (matchResult == 'G') {
            fantasyPoints = fantasyPoints + 5;
        } else if (matchResult == 'E') {
            fantasyPoints = fantasyPoints + 2;
        }
        
        // --- DEFENDER LOGIC ---
        return fantasyPoints;
    }

    private static int calculateRedCard(boolean redCard, int fantasyPoints) {
        if (redCard == true) fantasyPoints = fantasyPoints - 5;
        return fantasyPoints;
    }

    private static int calculateYellowCard(boolean yellowCard, int fantasyPoints) {
        if (yellowCard == true) fantasyPoints = fantasyPoints - 3;
        return fantasyPoints;
    }

    private static int addGoalScore(int goals, int fantasyPoints) {
        final int GOAL_SCORE=5;
        for (int i = 0; i < goals; i++) {
            fantasyPoints = fantasyPoints +GOAL_SCORE;
        }
        return fantasyPoints;
    }

    private static boolean hasPlayedMoreThanSixtyMins(int minutes) {
        return minutes >= 60;
    }

    private static boolean hasPlayedUntilSixtyMins(int minutes) {
        return minutes > 0 && minutes < 60;
    }
}

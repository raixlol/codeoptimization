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
        int fantasyPoints = 0; 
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
                fantasyPoints = fantasyPoints + POINTS_PLAYER_FEW_MINUTES;
            } else if (hasPlayedMoreThanSixtyMins(minutes)) {
                fantasyPoints = fantasyPoints + POINTS_PLAYED_FULL_GAME;
            }
            fantasyPoints = addGoalScore(goals, fantasyPoints);

            fantasyPoints = fantasyPoints + (assists * 6);

            // 1 point per save
            fantasyPoints = fantasyPoints + saves; 
            
            if (goalsAgainst == 0) {
                fantasyPoints = fantasyPoints + 5; 
            } else if (goalsAgainst == 1) {
                fantasyPoints = fantasyPoints + 3;
            } else if (goalsAgainst == 2) {
                fantasyPoints = fantasyPoints + 1;
            }

            fantasyPoints = calculateYellowCard(yellowCard, fantasyPoints); 
            fantasyPoints = calculateRedCard(redCard, fantasyPoints);
            
            if (matchResult == 'G') {
                fantasyPoints = fantasyPoints + 5;
            } else if (matchResult == 'E') {
                fantasyPoints = fantasyPoints + 2;
            }

        // --- DEFENDER LOGIC ---
        } else if (position.equals("DEFENSA")) {
            if (hasPlayedUntilSixtyMins(minutes)) {
                fantasyPoints = fantasyPoints + 3;
            } else if (hasPlayedMoreThanSixtyMins(minutes)) {
                fantasyPoints = fantasyPoints + 5;
            }

            for (int i = 0; i < goals; i++) {
                fantasyPoints = fantasyPoints + 5;
            }

            fantasyPoints = fantasyPoints + (assists * 6);

            if (goalsAgainst == 0) {
                fantasyPoints = fantasyPoints + 5; 
            } else if (goalsAgainst == 1) {
                fantasyPoints = fantasyPoints + 3;
            } else if (goalsAgainst == 2) {
                fantasyPoints = fantasyPoints + 1;
            }

            fantasyPoints = calculateYellowCard(yellowCard, fantasyPoints);
            fantasyPoints = calculateRedCard(redCard, fantasyPoints);
            
            if (matchResult == 'G') {
                fantasyPoints = fantasyPoints + 5;
            } else if (matchResult == 'E') {
                fantasyPoints = fantasyPoints + 2;
            }

        // --- MIDFIELDER LOGIC ---
        } else if (position.equals("MEDIO")) {
            if (hasPlayedUntilSixtyMins(minutes)) {
                fantasyPoints = fantasyPoints + 3;
            } else if (hasPlayedMoreThanSixtyMins(minutes)) {
                fantasyPoints = fantasyPoints + 5;
            }

            for (int i = 0; i < goals; i++) {
                fantasyPoints = fantasyPoints + 5;
            }

            fantasyPoints = fantasyPoints + (assists * 6);

            fantasyPoints = calculateYellowCard(yellowCard, fantasyPoints);
            fantasyPoints = calculateRedCard(redCard, fantasyPoints);
            
            if (matchResult == 'G') {
                fantasyPoints = fantasyPoints + 5;
            } else if (matchResult == 'E') {
                fantasyPoints = fantasyPoints + 2;
            }

        // --- FORWARD LOGIC ---
        } else if (position.equals("DELANTERO")) {
            if (hasPlayedUntilSixtyMins(minutes)) {
                fantasyPoints = fantasyPoints + 3;
            } else if (hasPlayedMoreThanSixtyMins(minutes)) {
                fantasyPoints = fantasyPoints + 5;
            }

            for (int i = 0; i < goals; i++) {
                fantasyPoints = fantasyPoints + 6;
            }

            fantasyPoints = fantasyPoints + (assists * 5);

            fantasyPoints = calculateYellowCard(yellowCard, fantasyPoints);
            fantasyPoints = calculateRedCard(redCard, fantasyPoints);
            
            if (matchResult == 'G') {
                fantasyPoints = fantasyPoints + 5;
            } else if (matchResult == 'E') {
                fantasyPoints = fantasyPoints + 2;
            }
        }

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

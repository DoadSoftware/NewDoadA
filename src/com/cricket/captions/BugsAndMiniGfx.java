package com.cricket.captions;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;

import com.cricket.containers.LowerThird;
import com.cricket.controller.IndexController;
import com.cricket.model.BatBallGriff;
import com.cricket.model.BattingCard;
import com.cricket.model.BestStats;
import com.cricket.model.BowlingCard;
import com.cricket.model.Bugs;
import com.cricket.model.Configuration;
import com.cricket.model.EverestBugs;
import com.cricket.model.Fixture;
import com.cricket.model.ForeignLanguageData;
import com.cricket.model.HeadToHeadPlayer;
import com.cricket.model.Inning;
import com.cricket.model.LeagueTable;
import com.cricket.model.MatchAllData;
import com.cricket.model.MultiLanguageDatabase;
import com.cricket.model.OverByOverData;
import com.cricket.model.Partnership;
import com.cricket.model.PerformanceBug;
import com.cricket.model.Player;
import com.cricket.model.Setup;
import com.cricket.model.Statistics;
import com.cricket.model.StatsType;
import com.cricket.model.Team;
import com.cricket.model.Tournament;
import com.cricket.model.VariousText;
import com.cricket.service.CricketService;
import com.cricket.util.CricketFunctions;
import com.cricket.util.CricketUtil;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class BugsAndMiniGfx 
{
	public String status = "",homecolor = "", awaycolor = "",WhichGroup = "",containerName = "", previous_sixes = "",today_sixes="",
			previous_fours = "",today_fours="",logoCategory = "",reviewData="";
	public int FirstPlayerId, rowId1 = 0, plyr_count=0, numberOfRows = 0,omo=0,whichTeam;
	public String WhichScoreCard, WhichProfile, WhichStyle, WhichType, 
			containerName_2 = "",containerName_3 = "",containerName_4 = "",logo_name = "" , color_name = "",
			logo_name1 = "" , color_name1 = "",Player_photo="", whichGFX = "",whichtype = "", phaseWiseScore = "",sponsor = "",
			manhattanOrNot = "";

	public boolean isVisited = false;
	int fallOfWickets;
	public static int  index_Player =0;
	int rowId=0, omo_num=0;
	String cont_name = "",text_name = "",stats_text="";
	public Player outPlayer,inPlayer;
	
	@JsonIgnore
	public List<PrintWriter> print_writers; 
	public Configuration config;
	public List<Bugs> bugs;
	public List<EverestBugs> everestBugs;
	public List<Team> Teams;
	public List<VariousText> VariousText;
	public List<HeadToHeadPlayer> headToHead;
	public List<Player> Players;
	//public List<Bugs> bugs;
	public List<MatchAllData> tournament_matches;
	public List<PerformanceBug> performanceBugs;
	public List<Tournament> past_tournament_stats;
	public List<Tournament> tournament_stats;
	
	public List<String> this_data_str = new ArrayList<String>();
	ArrayList<BestStats> bowler_data = new ArrayList<BestStats>();
	ArrayList<BestStats> batter_data = new ArrayList<BestStats>();
	public List<Tournament> this_series = new ArrayList<Tournament>();
	public List<BestStats> top_batsman_beststats = new ArrayList<BestStats>();
	public List<BestStats> top_bowler_beststats = new ArrayList<BestStats>();
	public List<OverByOverData> manhattan = new ArrayList<OverByOverData>();
	public ArrayList<String> overWiseData = new ArrayList<>();
	
	//public FallOfWicket fallOfWickets;
	public BattingCard battingCard;
	public BowlingCard bowlingCard;
	public Partnership partnership,partnership1;
	public VariousText variousText;
	public Inning inning;
	public Player player;
	public Statistics stat;
	public StatsType statsType;
	public List<Statistics> statistics;
	public List<StatsType> statsTypes;
	public List<BattingCard> playerCards;
	public LeagueTable leagueTable;
	
	public MultiLanguageDatabase multilanguagedata;
	public ForeignLanguageData howOut;
	public List<ForeignLanguageData> foreignLanguageDataList;
	public List<ForeignLanguageData> foreignLanguageData = new ArrayList<ForeignLanguageData>();
	public List<ForeignLanguageData> foreignLanguageOmo = new ArrayList<ForeignLanguageData>();
	
	Set<String> processedMatches = new HashSet<>();
	Map<String, HeadToHeadPlayer> playerMatchData = new HashMap<>();
	
	@JsonIgnore
	public CricketService cricketService;
	
	public Team team;
	public Bugs bug;
	public EverestBugs everestBug;
	public PerformanceBug performanceBug;
	public Tournament tournament;
	
	public BugsAndMiniGfx() {
		super();
	}
	
	public BugsAndMiniGfx(List<PrintWriter> print_writers, Configuration config, List<Bugs> bugs, List<PerformanceBug> performanceBugs, List<Team> teams, 
			List<VariousText> VariousText,CricketService cricketService,List<HeadToHeadPlayer> headToHead, List<MatchAllData> tournament_matches,
			List<Statistics> statistics, List<StatsType> statsTypes, List<Tournament> past_tournament_stats,List<EverestBugs> everestBugs,
			List<Player> players) {
		super();
		this.print_writers = print_writers;
		this.config = config;
		this.bugs = bugs;
		this.everestBugs = everestBugs;
		this.Teams = teams;
		this.VariousText = VariousText;
		this.cricketService = cricketService;
		this.headToHead = headToHead;
		this.tournament_matches = tournament_matches;
		this.performanceBugs = performanceBugs;
		this.statistics = statistics;
		this.statsTypes = statsTypes;
		this.past_tournament_stats = past_tournament_stats;
		this.Players = players;
		foreignLanguageData.add(new ForeignLanguageData("", "", "", ""));
		foreignLanguageOmo.add(new ForeignLanguageData("0", "2", "3", "1"));
	}
	public static String getOrdinalMatch(String matchNumber) {
	    // matchNumber looks like "match 01"
	    // Extract the number part
	    String[] parts = matchNumber.split(" ");
	    int num = Integer.parseInt(parts[1]);

	    // Convert number to ordinal word
	    switch (num) {
	        case 1: return "First";
	        case 2: return "Second";
	        case 3: return "Third";
	        case 4: return "Fourth";
	        case 5: return "Fifth";
	        case 6: return "Sixth";
	        case 7: return "Seventh";
	        case 8: return "Eighth";
	        case 9: return "Ninth";
	        case 10: return "Tenth";
	        default: return num + "th"; // fallback
	    }
	}
	public static double customRound(double num) {
        int firstDecimal = (int) ((num * 10) % 10); // get first decimal digit

        if (firstDecimal == 1 || firstDecimal == 6) {
            return Math.ceil(num); // round up to next whole number
        } else {
            return num; // keep same decimal value
        }
    }
	
	public static String getMatchCode(String matchName) {
	    // Handle null or empty input safely
	    if (matchName == null || matchName.trim().isEmpty()) {
	        return "";
	    }
	    matchName = matchName.trim();

	    // Bypass special matches like semi-final, final, qualifier etc.
	    if (!matchName.toUpperCase().startsWith("MATCH")) {
	        return matchName;
	    }

	    try {
	        // Extract number from "MATCH 01", "MATCH 02" etc.
	        String numberPart = matchName.replaceAll("[^0-9]", "");

	        int num = Integer.parseInt(numberPart);

	        return "M" + num;

	    } catch (Exception e) {
	        // If parsing fails, return original value safely
	        return matchName;
	    }
	}
	
	public String populateMiniPhaseWise(int WhichSide, String whatToProcess, MatchAllData matchAllData) throws StreamReadException, DatabindException, NumberFormatException, FileNotFoundException, IOException, InterruptedException {
		if (matchAllData == null || matchAllData.getMatch() == null || matchAllData.getMatch().getInning() == null) {
			status = "populateMiniScorecard match is null Or Inning is null";
		} else {
			inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getInningNumber() == Integer.valueOf(whatToProcess.split(",")[1]))
					.findAny().orElse(null);
			if(inning == null) {
				return "populateMiniScorecard Inning is null";
			}
			
			manhattan = CricketFunctions.getOverByOverData(matchAllData, inning.getInningNumber(),"MANHATTAN" ,matchAllData.getEventFile().getEvents());
			overWiseData = new ArrayList<String>();
			
			for (int i = 1; i <= matchAllData.getSetup().getMaxOvers(); i += 10) {
			    
				int totalRuns = 0,totalWickets=0;
			    int endOver = Math.min(i + 9, matchAllData.getSetup().getMaxOvers());
			    
			    for (int j = i; j < i + 10 && j <= matchAllData.getSetup().getMaxOvers(); j++) {
			        if (j < manhattan.size()) {
			            totalRuns += Integer.valueOf(manhattan.get(j).getOverTotalRuns());
			            totalWickets += Integer.valueOf(manhattan.get(j).getOverTotalWickets());
			        }
			    }
			    
			    overWiseData.add(i + "-" + endOver + "_" + totalRuns + "-" + totalWickets);
			}
		}
		if(populateMiniBody(WhichSide, whatToProcess.split(",")[0],matchAllData, Integer.valueOf(whatToProcess.split(",")[1])) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populateMiniScorecard(int WhichSide, String whatToProcess, MatchAllData matchAllData) throws StreamReadException, DatabindException, NumberFormatException, FileNotFoundException, IOException, InterruptedException {
		if (matchAllData == null || matchAllData.getMatch() == null || matchAllData.getMatch().getInning() == null) {
			status = "populateMiniScorecard match is null Or Inning is null";
		} else {
			inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getInningNumber() == Integer.valueOf(whatToProcess.split(",")[1]))
					.findAny().orElse(null);
			if(inning == null) {
				return "populateMiniScorecard Inning is null";
			}
		}
		if(populateMiniBody(WhichSide, whatToProcess.split(",")[0],matchAllData, Integer.valueOf(whatToProcess.split(",")[1])) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populateMiniBowlingcard(int WhichSide, String whatToProcess, MatchAllData matchAllData) throws StreamReadException, DatabindException, NumberFormatException, FileNotFoundException, IOException, InterruptedException {
		if (matchAllData == null || matchAllData.getMatch() == null || matchAllData.getMatch().getInning() == null) {
			status = "populateMiniBowlingcard match is null Or Inning is null";
		} else {
			inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getInningNumber() == Integer.valueOf(whatToProcess.split(",")[1]))
					.findAny().orElse(null);
			if(inning == null) {
				return "populateMiniBowlingcard Inning is null";
			}
		}
		if(populateMiniBody(WhichSide, whatToProcess.split(",")[0],matchAllData, Integer.valueOf(whatToProcess.split(",")[1])) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populatePointsTable(String whatToProcess, MatchAllData matchAllData,int WhichSide) throws InterruptedException, JAXBException, StreamReadException, DatabindException, FileNotFoundException, IOException
	{
		switch (config.getBroadcaster().toUpperCase()) {
		case Constants.ACC: case Constants.PAK_U19:
			if(new File(CricketUtil.CRICKET_DIRECTORY + CricketUtil.LEAGUE_TABLE_DIRECTORY + WhichGroup + CricketUtil.XML_EXTENSION).exists()) {
				leagueTable = (LeagueTable)JAXBContext.newInstance(LeagueTable.class).createUnmarshaller().unmarshal(
						new File(CricketUtil.CRICKET_DIRECTORY + CricketUtil.LEAGUE_TABLE_DIRECTORY + WhichGroup + CricketUtil.XML_EXTENSION));
			}
			break;
		default:
			if(new File(CricketUtil.CRICKET_DIRECTORY + CricketUtil.LEAGUE_TABLE_DIRECTORY + "LeagueTable" + CricketUtil.XML_EXTENSION).exists()) {
				leagueTable = (LeagueTable)JAXBContext.newInstance(LeagueTable.class).createUnmarshaller().unmarshal(
						new File(CricketUtil.CRICKET_DIRECTORY + CricketUtil.LEAGUE_TABLE_DIRECTORY + "LeagueTable" + CricketUtil.XML_EXTENSION));
			}
			break;
		}
		
		if(leagueTable == null) {
			return "populatePointsTable : League Table is null";
		}
		
		if(populateMiniBody(WhichSide, whatToProcess.split(",")[0],matchAllData, 0) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populateGriff(String whatToProcess,int WhichSide,MatchAllData matchAllData) throws StreamReadException, DatabindException, FileNotFoundException, IOException, InterruptedException {
		FirstPlayerId = Integer.valueOf(whatToProcess.split(",")[2]);
		
		inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getInningNumber() == Integer.valueOf(whatToProcess.split(",")[1])).findAny().orElse(null);
		if(inning == null) {
			return "populateBatThisMatch: Current Inning NOT found in this match";
		}
		
		player = cricketService.getAllPlayer().stream().filter(plyr ->plyr.getPlayerId() == Integer.valueOf(whatToProcess.split(",")[2])).findAny().orElse(null);
		if(player == null) {
			return "player not found";
		}
		
		team = Teams.stream().filter(tm->tm.getTeamId() == player.getTeamId()).findAny().orElse(null);
		if(team == null) {
			return "Can't find team of the player";
		}
		
		if(populateMiniBody(WhichSide, whatToProcess.split(",")[0], matchAllData, inning.getInningNumber()) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populateSponsor(int WhichSide, String whatToProcess, MatchAllData matchAllData,List<EverestBugs> bg) {
		
		everestBug = everestBugs.stream().filter(eb -> eb.getBugId() == Integer.valueOf(whatToProcess.split(",")[2])).findAny().orElse(null);
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populateBugSixDistance(String whatToProcess, MatchAllData matchAllData, int whichSide) {
		inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getInningNumber() == Integer.valueOf(whatToProcess.split(",")[1])).findAny().orElse(null);
		if(inning == null) {
			return "inning is null";
		}
		if(PopulateBugBody(whichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populateWicketSequencing(String whatToProcess,MatchAllData matchAllData,int WhichSide)
	{
		if (matchAllData == null || matchAllData.getMatch() == null || matchAllData.getMatch().getInning() == null) {
			status = "populateWicketSequencing match is null Or Inning is null";
		} else {
			inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getInningNumber() == Integer.valueOf(whatToProcess.split(",")[1])).findAny().orElse(null);
			if(inning == null) {
				return "populateWicketSequencing Inning is null";
			}
			
			player = CricketFunctions.getPlayerFromMatchData(Integer.valueOf(whatToProcess.split(",")[2]), matchAllData);
			battingCard = inning.getBattingCard().stream().filter(bc->bc.getPlayerId() == player.getPlayerId()).findAny().orElse(null);
			team = Teams.stream().filter(tm -> tm.getTeamId() == player.getTeamId()).findAny().orElse(null);
			if(team == null) {
				return "populateWicketSequencing: Team id [" + battingCard.getPlayer().getTeamId() + "] from database is returning NULL";
			}
		}
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populateBowlerWicketSequencing(String whatToProcess,MatchAllData matchAllData,int WhichSide) throws IOException, InterruptedException
	{
		if (matchAllData == null || matchAllData.getMatch() == null || matchAllData.getMatch().getInning() == null) {
			status = "populateWicketSequencing match is null Or Inning is null";
		} else {
			inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getInningNumber() == Integer.valueOf(whatToProcess.split(",")[1])).findAny().orElse(null);
			if(inning == null) {
				return "populateWicketSequencing Inning is null";
			}
			player = CricketFunctions.getPlayerFromMatchData(Integer.valueOf(whatToProcess.split(",")[2]), matchAllData);			
			
			battingCard = inning.getBattingCard().stream().filter(bc->bc.getPlayerId() == Integer.valueOf(whatToProcess.split(",")[4])).findAny().orElse(null);
			
			team = Teams.stream().filter(tm -> tm.getTeamId() == player.getTeamId()).findAny().orElse(null);
			if(team == null) {
				return "populateWicketSequencing: Team id [" + battingCard.getPlayer().getTeamId() + "] from database is returning NULL";
			}
		}
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	
	public String populateImpact(String whatToProcess,int WhichSide,MatchAllData matchAllData) throws InterruptedException, JsonMappingException, JsonProcessingException
	{
		if (matchAllData == null || matchAllData.getMatch() == null || matchAllData.getMatch().getInning() == null) {
			return status;
		} else {
			inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getIsCurrentInning().equalsIgnoreCase(CricketUtil.YES)).findAny().orElse(null);
			
			if(inning == null) {
				return status;
			}
		}
		team = Teams.stream().filter(tm -> tm.getTeamId() == Integer.valueOf(whatToProcess.split(",")[2])).findAny().orElse(null);
		
		outPlayer =  Players.stream().filter(plyr -> plyr.getPlayerId() == Integer.valueOf(whatToProcess.split(",")[3])).findAny().orElse(null);
		inPlayer =  Players.stream().filter(plyr -> plyr.getPlayerId() == Integer.valueOf(whatToProcess.split(",")[4])).findAny().orElse(null);
		
		if(PopulateBugBody(WhichSide, whatToProcess, matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	
	public String populatePerformanceBug(String whatToProcess, int whichSide, MatchAllData matchAllData) {
		performanceBug = performanceBugs.stream().filter(p -> p.getBugId() == Integer.valueOf(whatToProcess.split(",")[2])).findAny().orElse(null);
		System.out.println(performanceBug.toString());
		if(performanceBug == null) {
			return "performanceBug: performanceBug is returning NULL";
		}
		if(performanceBug.getFlag() != null) {
			team = Teams.stream().filter(tm -> tm.getTeamBadge().equalsIgnoreCase(performanceBug.getFlag())).findAny().orElse(null);
			if(team == null) {
				return "performanceBug: Flag in database is returning NULL";
			}
		}
		
		if(PopulateBugBody(whichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populateThisMatchFourCounter(String whatToProcess,int WhichSide,MatchAllData matchAllData) throws CloneNotSupportedException {
		
		this_data_str = new ArrayList<String>();
		
		today_fours = String.valueOf(CricketFunctions.extracttournamentFoursAndSixesData("CURRENT_MATCH_DATA", null, matchAllData, null).getTournament_fours());
//		today_fours = String.valueOf(CricketFunctions.extracttournamentFoursAndSixes("CURRENT_MATCH_DATA",tournament_matches, matchAllData, null).getTournament_fours());
		
		if(Integer.valueOf(today_fours) > 0 && matchAllData.getEventFile().getEvents().get(matchAllData.getEventFile().getEvents().size()-1).getEventType().equalsIgnoreCase(CricketUtil.FOUR)) {
			if(matchAllData.getEventFile().getEvents().get(matchAllData.getEventFile().getEvents().size()-1).getEventWasABoundary() != null && 
					matchAllData.getEventFile().getEvents().get(matchAllData.getEventFile().getEvents().size()-1).getEventWasABoundary().equalsIgnoreCase(CricketUtil.YES)) {
				
				today_fours = String.valueOf(Integer.valueOf(today_fours));
			}
		}
		
		this_data_str.add(CricketFunctions.hundredsTensUnits(String.valueOf(Integer.valueOf(today_fours))));
		if(WhichSide == 1) {
			String new_four_value = String.valueOf((Integer.valueOf(today_fours) + 1));
			this_data_str.add(CricketFunctions.hundredsTensUnits(new_four_value));
		}
		
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populateThisMatchSixCounter(String whatToProcess,int WhichSide,MatchAllData matchAllData) throws CloneNotSupportedException {
		
		this_data_str = new ArrayList<String>();
		today_sixes = String.valueOf(CricketFunctions.extracttournamentFoursAndSixesData("CURRENT_MATCH_DATA", null, matchAllData, null).getTournament_sixes());
		
//		today_sixes = String.valueOf(CricketFunctions.extracttournamentFoursAndSixes("CURRENT_MATCH_DATA",tournament_matches, matchAllData, null).getTournament_sixes());
		
		if(Integer.valueOf(today_sixes) > 0 && matchAllData.getEventFile().getEvents().get(matchAllData.getEventFile().getEvents().size()-1).getEventType().equalsIgnoreCase(CricketUtil.SIX)) {
			if(matchAllData.getEventFile().getEvents().get(matchAllData.getEventFile().getEvents().size()-1).getEventWasABoundary() != null && 
					matchAllData.getEventFile().getEvents().get(matchAllData.getEventFile().getEvents().size()-1).getEventWasABoundary().equalsIgnoreCase(CricketUtil.YES)) {
				
				today_sixes = String.valueOf(Integer.valueOf(today_sixes));
			}
		}
		
		this_data_str.add(CricketFunctions.hundredsTensUnits(String.valueOf(Integer.valueOf(today_sixes))));
		if(WhichSide == 1) {
			String new_six_value = String.valueOf((Integer.valueOf(today_sixes) + 1));
			this_data_str.add(CricketFunctions.hundredsTensUnits(new_six_value));
		}
		
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populateFourCounter(String whatToProcess,int WhichSide,MatchAllData matchAllData) throws CloneNotSupportedException {
		
		this_data_str = new ArrayList<String>();
		today_fours = String.valueOf(CricketFunctions.extracttournamentFoursAndSixesData("CURRENT_MATCH_DATA", headToHead, matchAllData, null).getTournament_fours());
		
		if(Integer.valueOf(today_fours) > 0 && matchAllData.getEventFile().getEvents().get(matchAllData.getEventFile().getEvents().size()-1).getEventType().equalsIgnoreCase(CricketUtil.FOUR)) {
			if(matchAllData.getEventFile().getEvents().get(matchAllData.getEventFile().getEvents().size()-1).getEventWasABoundary() != null && 
					matchAllData.getEventFile().getEvents().get(matchAllData.getEventFile().getEvents().size()-1).getEventWasABoundary().equalsIgnoreCase(CricketUtil.YES)) {
				
				today_fours = String.valueOf(Integer.valueOf(today_fours));
			}
		}
		
		if(previous_fours.isEmpty()) {
			previous_fours = "0";
		}
		
		this_data_str.add(CricketFunctions.hundredsTensUnits(String.valueOf(Integer.valueOf(previous_fours) + Integer.valueOf(today_fours))));
		if(WhichSide == 1) {
			String new_four_value = String.valueOf((Integer.valueOf(previous_fours) + Integer.valueOf(today_fours) + 1));
			this_data_str.add(CricketFunctions.hundredsTensUnits(new_four_value));
		}
		
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populateLofLeaderBoard(int WhichSide, String whatToProcess, MatchAllData matchAllData, int WhichInning) throws JsonMappingException, JsonProcessingException {
		tournament_stats = new ArrayList<Tournament>();
		tournament_stats = CricketFunctions.extractTournamentData("CURRENT_MATCH_DATA", false, headToHead, cricketService, 
				matchAllData, past_tournament_stats);
		
		if(tournament_stats == null) {
			return "populateLofLeaderBoard : Tournament Stats is Null";
		}
		
		switch (whatToProcess.split(",")[0]) {
		case "Alt_Shift_K": 
			Collections.sort(tournament_stats,new CricketFunctions.BatsmenMostRunComparator());
			break;
		case "Alt_Shift_X":
			Collections.sort(tournament_stats,new CricketFunctions.BowlerWicketsComparator());
			break;
		case "Alt_Shift_T":
			Collections.sort(tournament_stats,new CricketFunctions.BatsmanFoursComparator());
			break;
		case "Alt_Shift_V":
			Collections.sort(tournament_stats,new CricketFunctions.BatsmanSixesComparator());
			break;
		case "Alt_Shift_Z":
			Collections.sort(tournament_stats,new CricketFunctions.BestBatsmanStrikeRateComparator());
			break;
		case "Alt_Shift_Y":
			Collections.sort(tournament_stats,new CricketFunctions.BestBowlerEconomyComparator());
			break;
		case "Alt_Shift_C":
			top_batsman_beststats = new ArrayList<BestStats>();
			for(Tournament tourn : tournament_stats) {
				for(BestStats bs : tourn.getBatsman_best_Stats()) {
					top_batsman_beststats.add(CricketFunctions.getProcessedBatsmanBestStats(bs));
				}
			}
			Collections.sort(top_batsman_beststats,new CricketFunctions.BatsmanBestStatsComparator());
			break;
		case "Alt_Shift_B":
			top_bowler_beststats = new ArrayList<BestStats>();
			for(Tournament tourn : tournament_stats) {
				for(BestStats bs : tourn.getBowler_best_Stats()) {
					top_bowler_beststats.add(CricketFunctions.getProcessedBowlerBestStats(bs));
				}
			}
			Collections.sort(top_bowler_beststats,new CricketFunctions.BowlerBestStatsComparator());
			break;
		}
		
		status = PopulateLofHeader(WhichSide, whatToProcess.split(",")[0], matchAllData);
		if(status == Constants.OK) {
			status = PopulateLofBody(WhichSide, whatToProcess.split(",")[0], matchAllData);
		} else {
			return status;
		}
		
		return status;
	}
	public String populateCounter(String whatToProcess,int WhichSide,MatchAllData matchAllData) throws CloneNotSupportedException {
		
		this_data_str = new ArrayList<String>();
		today_sixes = String.valueOf(CricketFunctions.extracttournamentFoursAndSixesData("CURRENT_MATCH_DATA", headToHead, matchAllData, null).getTournament_sixes());
		
		if(Integer.valueOf(today_sixes) > 0 && matchAllData.getEventFile().getEvents().get(matchAllData.getEventFile().getEvents().size()-1).getEventType().equalsIgnoreCase(CricketUtil.SIX)) {
			if(matchAllData.getEventFile().getEvents().get(matchAllData.getEventFile().getEvents().size()-1).getEventWasABoundary() != null && 
					matchAllData.getEventFile().getEvents().get(matchAllData.getEventFile().getEvents().size()-1).getEventWasABoundary().equalsIgnoreCase(CricketUtil.YES)) {
				
				today_sixes = String.valueOf(Integer.valueOf(today_sixes));
			}
		}
		
		if(previous_sixes.isEmpty()) {
			previous_sixes = "0";
		}
		System.out.println("previous_sixes - " + previous_sixes);
		System.out.println("today_sixes - " + today_sixes);
		
		this_data_str.add(CricketFunctions.hundredsTensUnits(String.valueOf(Integer.valueOf(previous_sixes) + Integer.valueOf(today_sixes))));
		if(WhichSide == 1) {
			String new_six_value = String.valueOf((Integer.valueOf(previous_sixes) + Integer.valueOf(today_sixes) + 1));
			this_data_str.add(CricketFunctions.hundredsTensUnits(new_six_value));
		}
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String bugsCurrPartnership(String whatToProcess,MatchAllData matchAllData,int WhichSide) throws Exception {
		
		if (matchAllData == null || matchAllData.getMatch() == null || matchAllData.getMatch().getInning() == null) {
			return "bugsCurrPartnership match is null Or Inning is null";
		} else {
			inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getIsCurrentInning().equalsIgnoreCase(CricketUtil.YES)).findAny().orElse(null);
			if(inning == null) {
				return "bugsCurrPartnership Inning is null";
			}
			
//			partnership = inning.getPartnerships().stream().filter(pship -> pship.getPartnershipNumber() == 
//					inning.getPartnerships().get(inning.getPartnerships().size()-1).getPartnershipNumber()).findAny().orElse(null);
			
			List<Partnership > part = CricketFunctions.ConcussedPartnership(matchAllData.getMatch(), inning.getInningNumber());
			partnership = part.get(part.size()-1);
			
//			partnership = part.stream().filter(pship -> pship.getPartnershipNumber() == 
//					part.get(part.size()-1).getPartnershipNumber()).findAny().orElse(null);
			
			for(BattingCard bc : inning.getBattingCard()) {
				if(bc.getPlayerId() == partnership.getFirstBatterNo()) {
					partnership.setFirstPlayer(bc.getPlayer());
				}
				if(bc.getPlayerId() == partnership.getSecondBatterNo()) {
					partnership.setSecondPlayer(bc.getPlayer());
				}
			}
			if(partnership == null) {
				return "bugsCurrPartnership Partnership is null";
			}
			team = Teams.stream().filter(tm -> tm.getTeamId() == inning.getBattingTeamId()).findAny().orElse(null);
			if(team == null) {
				return "bugsCurrPartnership: Team id [" + inning.getBattingTeamId() + "] from database is returning NULL";
			}
		}
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String bugMultiPartnership(String whatToProcess,MatchAllData matchAllData,int WhichSide) throws Exception {
		
		if (matchAllData == null || matchAllData.getMatch() == null || matchAllData.getMatch().getInning() == null) {
			return "bugMultiPartnership match is null Or Inning is null";
		} else {
			inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getInningNumber() == Integer.valueOf(whatToProcess.split(",")[1])).findAny().orElse(null);
			if(inning == null) {
				return "bugMultiPartnership Inning is null";
			}
			
			//partnership = inning.getPartnerships().stream().filter(pship -> pship.getPartnershipNumber() == Integer.valueOf(whatToProcess.split(",")[2])).findAny().orElse(null);
			List<Partnership > part = CricketFunctions.ConcussedPartnership(matchAllData.getMatch(), inning.getInningNumber());
			partnership = part.get(Integer.valueOf(whatToProcess.split(",")[2]) - 1);
			partnership1 = part.get(part.size()-1);
						
			for(BattingCard bc : inning.getBattingCard()) {
				if(bc.getPlayerId() == partnership.getFirstBatterNo()) {
					partnership.setFirstPlayer(bc.getPlayer());
				}
				if(bc.getPlayerId() == partnership.getSecondBatterNo()) {
					partnership.setSecondPlayer(bc.getPlayer());
				}
			}
			if(partnership == null) {
				return "bugMultiPartnership Partnership is null";
			}
			team = Teams.stream().filter(tm -> tm.getTeamId() == inning.getBattingTeamId()).findAny().orElse(null);
			if(team == null) {
				return "bugMultiPartnership: Team id [" + inning.getBattingTeamId() + "] from database is returning NULL";
			}
		}
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String bugsDB(String whatToProcess,int WhichSide,MatchAllData matchAllData) {
		bug = this.bugs.stream().filter(bug -> bug.getBugId() == Integer.valueOf(whatToProcess.split(",")[2])).findAny().orElse(null);
		if(bug == null) {
			return "bugsDB: bug is returning NULL";
		}
		
		if(bug.getFlag() != null) {
			team = Teams.stream().filter(tm -> tm.getTeamName4().equalsIgnoreCase(bug.getFlag())).findAny().orElse(null);
			if(team == null) {
				return "bugsDB: Flag in database is returning NULL";
			}
		}
		
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populateBowlScore(String whatToProcess,MatchAllData matchAllData,int WhichSide)
	{
		if (matchAllData == null || matchAllData.getMatch() == null || matchAllData.getMatch().getInning() == null) {
			status = "populateBowlScore match is null Or Inning is null";
		} else {
			inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getInningNumber() == Integer.valueOf(whatToProcess.split(",")[1])).findAny().orElse(null);
			if(inning == null) {
				return "populateBowlScore Inning is null";
			}
			bowlingCard = inning.getBowlingCard().stream().filter(boc -> boc.getPlayerId() == Integer.valueOf(whatToProcess.split(",")[2])).findAny().orElse(null);
			if(bowlingCard == null) {
				return "populateBowlScore Bowling is null";
			}
			team = Teams.stream().filter(tm -> tm.getTeamId() == bowlingCard.getPlayer().getTeamId()).findAny().orElse(null);
			if(team == null) {
				return "populateBowlScore: Team id [" + bowlingCard.getPlayer().getTeamId() + "] from database is returning NULL";
			}
		}
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;;
		}
		return status;		
	}
	
	public String populateBugTarget(String whatToProcess,MatchAllData matchAllData,int WhichSide)
	{
		if (matchAllData == null || matchAllData.getMatch() == null || matchAllData.getMatch().getInning() == null) {
			status = "populateBugTarget match is null Or Inning is null";
		} else {
			inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getInningNumber() == Integer.valueOf(whatToProcess.split(",")[1]))
					.findAny().orElse(null);
				
			if(inning == null) {
				return "populateTarget: Current Inning NOT found in this match";
			}
			
//			if(inning.getInningNumber() == 1) {
//				return "populateTarget: Current Inning is 1";
//			}
		}
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	
	public String populateBatScore(String whatToProcess,MatchAllData matchAllData,int WhichSide)
	{
		if (matchAllData == null || matchAllData.getMatch() == null || matchAllData.getMatch().getInning() == null) {
			status = "populateBatScore match is null Or Inning is null";
		} else {
			inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getInningNumber() == Integer.valueOf(whatToProcess.split(",")[1])).findAny().orElse(null);
			if(inning == null) {
				return "populateBatScore Inning is null";
			}
			battingCard = inning.getBattingCard().stream().filter(bc -> bc.getPlayerId() == Integer.valueOf(whatToProcess.split(",")[2])).findAny().orElse(null);
			if(battingCard == null) {
				return "populateBatScore Batting is null";
			}
			team = Teams.stream().filter(tm -> tm.getTeamId() == battingCard.getPlayer().getTeamId()).findAny().orElse(null);
			if(team == null) {
				return "populateBatScore: Team id [" + battingCard.getPlayer().getTeamId() + "] from database is returning NULL";
			}
		}
		if(PopulateBugBody(WhichSide, whatToProcess, matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populateBugHighlight(String whatToProcess,MatchAllData matchAllData,int WhichSide, int whichInning)
	{
		if (matchAllData == null || matchAllData.getMatch() == null || matchAllData.getMatch().getInning() == null) {
			status = "populateBatScore match is null Or Inning is null";
		} else {
			inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getInningNumber() == whichInning).findAny().orElse(null);
			if(inning == null) {
				return "populateBatScore Inning is null";
			}
		}
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String bugsToss(String whatToProcess, MatchAllData matchAllData, int WhichSide) {
		if (matchAllData == null || matchAllData.getMatch() == null ||
			matchAllData.getMatch().getInning() == null|| matchAllData.getSetup() == null) {
			status = "BugsToss match is null Or Inning is null";
		} else {
			inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getIsCurrentInning().equalsIgnoreCase(CricketUtil.YES)).
					findAny().orElse(null);
			
			switch (config.getBroadcaster()) {
			case Constants.TRI_SERIES:  case Constants.MT20: case Constants.BAN_AFG_SERIES: case Constants.WCL: case Constants.ACC: case Constants.PAK_U19:
				team = Teams.stream().filter(tm->tm.getTeamName4().equalsIgnoreCase(whatToProcess.split(",")[2].split("-")[0])).findAny().orElse(null);
				break;
			case Constants.TG20: case Constants.APLT20:
				System.out.println(whatToProcess);
				team = Teams.stream().filter(tm->tm.getTeamName4().equalsIgnoreCase(whatToProcess.split(",")[2])).findAny().orElse(null);
				break;
			default:
				team = Teams.stream().filter(tm->tm.getTeamName4().equalsIgnoreCase(whatToProcess.split(",")[2].split("-")[0])).findAny().orElse(null);
				break;
			}
		}
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populatebugPowerplay(String whatToProcess,int WhichSide, MatchAllData matchAllData) {
		if (matchAllData == null || matchAllData.getMatch() == null ||
			matchAllData.getMatch().getInning() == null|| matchAllData.getSetup() == null) {
			status = "BugPowerplay match is null Or Inning is null";
		} else {
			
			System.out.println(whatToProcess);
			
			switch (config.getBroadcaster().toUpperCase()) {
			case Constants.TRI_SERIES:  case Constants.MT20: case Constants.TG20: case Constants.APLT20:
			case Constants.AFG_SERIES:
				inning = matchAllData.getMatch().getInning().stream().
				filter(inn -> inn.getInningNumber() == Integer.valueOf(whatToProcess.split(",")[2])).findAny().orElse(null);
				break;
			case Constants.BAN_AFG_SERIES: case Constants.WCL: //case Constants.AFG_SERIES: case Constants.ACC: case Constants.PAK_U19:
				inning = matchAllData.getMatch().getInning().stream().
				filter(inn -> inn.getInningNumber() == Integer.valueOf(whatToProcess.split(",")[1])).findAny().orElse(null);
				break;	
			default:
				inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getIsCurrentInning().equalsIgnoreCase(CricketUtil.YES)).
				findAny().orElse(null);
				break;
			}
		}
		
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}

	public String populateBugResult(String whatToProcess, MatchAllData matchAllData, int whichSide) {
		if (matchAllData == null || matchAllData.getMatch() == null || matchAllData.getMatch().getInning() == null|| matchAllData.getSetup() == null) {
				status = "populateBugResult match is null Or Inning is null";
		}else {
			inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getIsCurrentInning().equalsIgnoreCase(CricketUtil.YES)).findAny().orElse(null);
			if(inning == null) {
				return "populateBugResult match is null Or Inning is null";
			}else if(inning.getInningNumber() == 1) {
				return "populateBugResult only work in 2nd Inning";
			}
		}
		if(PopulateBugBody(whichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	
	public String populatePerformanceBug(String whatToProcess, MatchAllData matchAllData, int whichSide) {
		if (matchAllData == null || matchAllData.getMatch() == null ||
				matchAllData.getMatch().getInning() == null|| matchAllData.getSetup() == null) {
				status = "populateBugResult match is null Or Inning is null";
			} else {
				inning = matchAllData.getMatch().getInning().stream().
						filter(inn -> inn.getIsCurrentInning().equalsIgnoreCase(CricketUtil.YES)).
						findAny().orElse(null);
			}
			if(PopulateBugBody(whichSide, whatToProcess,matchAllData) == Constants.OK) {
				status = Constants.OK;
			}
			return status;
	}
	public String bugsDismissal(String whatToProcess,MatchAllData matchAllData,int WhichSide) {
		
		if (matchAllData == null || matchAllData.getMatch() == null || matchAllData.getMatch().getInning() == null) {
			return "bugsDismissal match is null Or Inning is null";
		} else {
			inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getInningNumber() == Integer.valueOf(whatToProcess.split(",")[1])).findAny().orElse(null);
			if(inning == null) {
				return "bugsDismissal Inning is null";
			}
			battingCard = inning.getBattingCard().stream().filter(bc -> bc.getPlayerId() == Integer.valueOf(whatToProcess.split(",")[2])).findAny().orElse(null);
			if(battingCard == null) {
				return "bugsDismissal Batting Card is null";
			}
			team = Teams.stream().filter(tm -> tm.getTeamId() == battingCard.getPlayer().getTeamId()).findAny().orElse(null);
			if(team == null) {
				return "bugsDismissal: Team id [" + battingCard.getPlayer().getTeamId() + "] from database is returning NULL";
			}
			
			sponsor = whatToProcess.split(",")[3];
		}
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populateBugReview(String whatToProcess,int WhichSide,MatchAllData matchAllData) throws IOException {
		
		reviewData = whatToProcess.split(",")[3].toUpperCase();
		team = Teams.stream().filter(tm->tm.getTeamId() == Integer.valueOf(whatToProcess.split(",")[2])).findAny().orElse(null);
		if(team == null) {
			return "Can't find team of the player";
		}
		if(PopulateBugBody(WhichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populatePopup(String whatToProcess, int whichSide, MatchAllData matchAllData){
		inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getInningNumber() == Integer.valueOf(whatToProcess.split(",")[1])).findAny().orElse(null);
		if(inning == null) {
			return "inning is null";
		}
		switch (whatToProcess.split(",")[0]) {
		case "Control_Shift_U":
			battingCard = inning.getBattingCard().stream().filter(bc->bc.getPlayerId() == Integer.valueOf(whatToProcess.split(",")[2])).findAny().orElse(null);
			if(battingCard == null) {
				return ": player [" + battingCard.getPlayer().getFull_name() + "] is not present in batting card";
			}
			break;

		case "Control_Shift_V":
			bowlingCard = inning.getBowlingCard().stream().filter(boc->boc.getPlayerId() == Integer.valueOf(whatToProcess.split(",")[2])).findAny().orElse(null);
			if(bowlingCard == null) {
				return ": player [" + bowlingCard.getPlayer().getFull_name() + "] is not present in bowlingCard";
			}
			break;
		}
		if(PopulateBugBody(whichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String populatePopupChangeOn(String whatToProcess, int whichSide, MatchAllData matchAllData){
		inning = matchAllData.getMatch().getInning().stream().filter(inn -> inn.getInningNumber() == Integer.valueOf(whatToProcess.split(",")[1])).findAny().orElse(null);
		if(inning == null) {
			return "inning is null";
		}
		switch (whatToProcess.split(",")[0]) {
		case "Control_Shift_U_change_on":
			battingCard = inning.getBattingCard().stream().filter(bc->bc.getPlayerId() == Integer.valueOf(whatToProcess.split(",")[2])).findAny().orElse(null);
			if(battingCard == null) {
				return ": player [" + battingCard.getPlayer().getFull_name() + "] is not present in batting card";
			}
			break;

		case "Control_Shift_V_change_on":
			bowlingCard = inning.getBowlingCard().stream().filter(boc->boc.getPlayerId() == Integer.valueOf(whatToProcess.split(",")[2])).findAny().orElse(null);
			if(bowlingCard == null) {
				return ": player [" + bowlingCard.getPlayer().getFull_name() + "] is not present in bowlingCard";
			}
			break;
		}
		if(populatePopupSubSideData(whichSide, whatToProcess,matchAllData) == Constants.OK) {
			status = Constants.OK;
		}
		return status;
	}
	public String PopulateBugBody(int WhichSide, String whatToProcess,MatchAllData matchAllData) {
		
		switch (config.getBroadcaster().toUpperCase()) {
		case Constants.BAN_AFG_SERIES: case Constants.WCL: case Constants.ACC: case Constants.PAK_U19: case Constants.AFG_SERIES:
			switch (whatToProcess.split(",")[0]) {
			case "r":
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$gfx_Review_Bug$DataAll$Side" + WhichSide + "$TopGrp$txt_Header1"
						+ "*GEOM*TEXT SET " + team.getTeamName1() + " REVIEW" + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$gfx_Review_Bug$DataAll$Side" + WhichSide + "$Bottom$txt_Header1"
						+ "*GEOM*TEXT SET " + reviewData + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$gfx_Review_Bug$BaseAll$TopBand$img_Base*TEXTURE*IMAGE SET " 
						+ Constants.AFG_SERIES_BASE1 + team.getTeamBadge() +"\0", print_writers);
				break;
			case "5":
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$band$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.BAN_AFG_SERIES_BASE2 + "EVENT" +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$base$img_base1*TEXTURE*IMAGE SET " 
							+ Constants.BAN_AFG_SERIES_BASE1 + "EVENT" +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$Select_Sponsor*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$Select_Sponsor$Cola*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_SPONSOR +
							"EaseMyTrip" + "\0", print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$Select_Sponsor*FUNCTION*Omo*vis_con SET 2\0", print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$band$img_Base2*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_BASE2 + "PAK" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$base$img_base1*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_BASE1 + "PAK" + "\0",print_writers);
					break;
				}
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$Sponsor$Sponsor$Rectangle*ACTIVE SET 1\0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$band$txt_Header*GEOM*TEXT SET FOURS - THIS MATCH\0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Unit*GEOM*TEXT SET " + this_data_str.get(0).split(",")[3] + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Ten*GEOM*TEXT SET " + this_data_str.get(0).split(",")[2] + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Hundread*GEOM*TEXT SET " + this_data_str.get(0).split(",")[1] + "\0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Unit*GEOM*TEXT SET " + this_data_str.get(1).split(",")[3] + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Ten*GEOM*TEXT SET " + this_data_str.get(1).split(",")[2] + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Hundread*GEOM*TEXT SET " + this_data_str.get(1).split(",")[1] + "\0", print_writers);
				
				if(Integer.valueOf(this_data_str.get(0).split(",")[1]) > 0) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Hundread*ACTIVE SET 1\0", print_writers);
				}else {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Hundread*ACTIVE SET 0\0", print_writers);
				}
				
				if(Integer.valueOf(this_data_str.get(1).split(",")[1]) > 0) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Hundread*ACTIVE SET 1\0", print_writers);
				}else {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Hundread*ACTIVE SET 0\0", print_writers);
				}
				
				break;	
			case ";":
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$band$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.BAN_AFG_SERIES_BASE2 + "EVENT" +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$base$img_base1*TEXTURE*IMAGE SET " 
							+ Constants.BAN_AFG_SERIES_BASE1 + "EVENT" +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$Select_Sponsor$Cola*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_SPONSOR +
							"BNW" + "\0", print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$Select_Sponsor$Cola*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_SPONSOR2 +
							"SuperCola" + "\0", print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$band$img_Base2*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_BASE2 + "PAK" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$base$img_base1*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_BASE1 + "PAK" + "\0",print_writers);
					break;
				}
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$Sponsor$Sponsor$Rectangle*ACTIVE SET 1\0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$band$txt_Header*GEOM*TEXT SET SIXES - THIS MATCH\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$Select_Sponsor*FUNCTION*Omo*vis_con SET 1\0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Unit*GEOM*TEXT SET "+this_data_str.get(0).split(",")[3] + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Ten*GEOM*TEXT SET "+this_data_str.get(0).split(",")[2] + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Hundread*GEOM*TEXT SET "+this_data_str.get(0).split(",")[1] + "\0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Unit*GEOM*TEXT SET "+this_data_str.get(1).split(",")[3] + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Ten*GEOM*TEXT SET "+this_data_str.get(1).split(",")[2] + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Hundread*GEOM*TEXT SET "+this_data_str.get(1).split(",")[1] + "\0", print_writers);
				
				if(Integer.valueOf(this_data_str.get(0).split(",")[1]) > 0) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Hundread*ACTIVE SET 1\0", print_writers);
				}else {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Hundread*ACTIVE SET 0\0", print_writers);
				}
				
				if(Integer.valueOf(this_data_str.get(1).split(",")[1]) > 0) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Hundread*ACTIVE SET 1\0", print_writers);
				}else {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Hundread*ACTIVE SET 0\0", print_writers);
				}
				
				break;
			case "Control_4": case "Control_5":
				switch (whatToProcess.split(",")[0]) {
				case "Control_4":
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$spon01*ACTIVE SET 1\0", print_writers);
					break;
				case "Control_5":
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$spon01*ACTIVE SET 1\0", print_writers);
					break;
				}
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$Sponsor$Sponsor$Rectangle*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$Select_Sponsor*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$Select_Sponsor$Cola*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_SPONSOR +
							"EaseMyTrip" + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$band$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.BAN_AFG_SERIES_BASE2 + "EVENT" +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$base$img_base1*TEXTURE*IMAGE SET " 
							+ Constants.BAN_AFG_SERIES_BASE1 + "EVENT" +"\0", print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$band$txt_Header"
							+ "*GEOM*TEXT SET FOURS - THIS TOURNAMENT\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$band$img_Base2*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_BASE2 + "PAK" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$base$img_base1*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_BASE1 + "PAK" + "\0",print_writers);
					break;
				case Constants.ACC: 
//					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$select_Sponsor*FUNCTION*Omo*vis_con SET 2\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$band$txt_Header*GEOM*TEXT SET FOURS - THIS TOURNAMENT\0", print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$Select_Sponsor*FUNCTION*Omo*vis_con SET 2\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$band$txt_Header*GEOM*TEXT SET FOURS THIS SERIES\0", print_writers);
					break;
				}
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Unit*GEOM*TEXT SET "+this_data_str.get(0).split(",")[3] + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Ten*GEOM*TEXT SET "+this_data_str.get(0).split(",")[2] + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Hundread*GEOM*TEXT SET "+this_data_str.get(0).split(",")[1] + "\0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Unit*GEOM*TEXT SET "+this_data_str.get(1).split(",")[3] + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Ten*GEOM*TEXT SET "+this_data_str.get(1).split(",")[2] + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Hundread*GEOM*TEXT SET "+this_data_str.get(1).split(",")[1] + "\0", print_writers);
				
				if(Integer.valueOf(this_data_str.get(0).split(",")[1]) > 0) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Hundread*ACTIVE SET 1\0", print_writers);
				}else {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Hundread*ACTIVE SET 0\0", print_writers);
				}
				
				if(Integer.valueOf(this_data_str.get(1).split(",")[1]) > 0) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Hundread*ACTIVE SET 1\0", print_writers);
				}else {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Hundread*ACTIVE SET 0\0", print_writers);
				}
				
				break;	
			case "6": case "Control_7":
				
				switch (whatToProcess.split(",")[0]) {
				case "6":
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$spon01*ACTIVE SET 1\0", print_writers);
					break;
				case "Control_7":
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$spon01*ACTIVE SET 1\0", print_writers);
					break;
				}
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$Sponsor$Sponsor$Rectangle*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$Select_Sponsor*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$Select_Sponsor$Cola*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_SPONSOR +
							"BNW" + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$band$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.BAN_AFG_SERIES_BASE2 + "EVENT" +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$base$img_base1*TEXTURE*IMAGE SET " 
							+ Constants.BAN_AFG_SERIES_BASE1 + "EVENT" +"\0", print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$band$txt_Header"
							+ "*GEOM*TEXT SET SIXES - THIS TOURNAMENT\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$band$img_Base2*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_BASE2 + "PAK" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$base$img_base1*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_BASE1 + "PAK" + "\0",print_writers);
					break;
				case Constants.ACC: 
//					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$select_Sponsor*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$band$txt_Header*GEOM*TEXT SET SIXES - THIS TOURNAMENT\0", print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$POP_ALL$Select_Sponsor*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$band$txt_Header*GEOM*TEXT SET SIXES THIS SERIES\0", print_writers);
					break;
				}
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Unit*GEOM*TEXT SET "+this_data_str.get(0).split(",")[3] + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Ten*GEOM*TEXT SET "+this_data_str.get(0).split(",")[2] + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Hundread*GEOM*TEXT SET "+this_data_str.get(0).split(",")[1] + "\0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Unit*GEOM*TEXT SET "+this_data_str.get(1).split(",")[3] + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Ten*GEOM*TEXT SET "+this_data_str.get(1).split(",")[2] + "\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Hundread*GEOM*TEXT SET "+this_data_str.get(1).split(",")[1] + "\0", print_writers);
				
				if(Integer.valueOf(this_data_str.get(0).split(",")[1]) > 0) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Hundread*ACTIVE SET 1\0", print_writers);
				}else {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_1$txt_Hundread*ACTIVE SET 0\0", print_writers);
				}
				
				if(Integer.valueOf(this_data_str.get(1).split(",")[1]) > 0) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Hundread*ACTIVE SET 1\0", print_writers);
				}else {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Tournament_Sixes$Data$Side_2$txt_Hundread*ACTIVE SET 0\0", print_writers);
				}
				
				break;
			case "Shift_C":
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$Select*FUNCTION*Omo*vis_con SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
							+ Constants.AFG_SERIES_BADGES + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*TRANSFORMATION*POSITION*Y SET 58\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 2\0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll"
							+ "*ACTIVE SET 1\0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$Info01"
							+ "*GEOM*TEXT SET " + "" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$Info02"
							+ "*GEOM*TEXT SET " + " " + "\0",print_writers);

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$group$Info03"
							+ "*GEOM*TEXT SET " + "SIX DISTANCE - " + whatToProcess.split(",")[2] + " METRES\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$group$Info04"
							+ "*GEOM*TEXT SET " + "" + "\0",print_writers);
					break;
				default:
					switch (config.getBroadcaster().toUpperCase()) {
					case Constants.BAN_AFG_SERIES: case Constants.WCL:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Six_Distance$img_Base2*TEXTURE*IMAGE SET " 
								+ Constants.BAN_AFG_SERIES_BASE2 + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Six_Distance$img_Text2*TEXTURE*IMAGE SET " 
								+ Constants.BAN_AFG_SERIES_TEXT2 + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
						break;
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Six_Distance$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 0\0",print_writers);

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Six_Distance$TextAll$img_Text2$txt_Header*GEOM*TEXT SET SIX DISTANCE\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Six_Distance$TextAll$img_Text2$txt_Distance*ANIMATION*KEY*$S*VALUE SET " 
							+ whatToProcess.split(",")[2] + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Six_Distance$TextAll$img_Text2$Meters*GEOM*TEXT SET METERS\0", print_writers);
					
					break;
				}
				
				break;
				
			case "Control_Shift_F3": 
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$Select*FUNCTION*Omo*vis_con SET 0\0",print_writers);

				String summary = "",team_name = "";
				switch(matchAllData.getSetup().getMatchType().toUpperCase()) {
				case "TEST":
					team_name = inning.getBatting_team().getTeamName1(); 
					summary = "NEED " + CricketFunctions.GetTargetData(matchAllData).getTargetRuns() + " RUNS TO WIN";
					break;
				default:
					if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.SUPER_OVER) && matchAllData.getSetup().getMaxOvers() == 1) {
						
						team_name = inning.getBatting_team().getTeamName1(); 
						summary = "NEED " + CricketFunctions.GetTargetData(matchAllData).getTargetRuns() + " RUNS TO WIN FROM " + (matchAllData.getSetup().getMaxOvers()*6) + " BALLS";
						
					}else {
						if(matchAllData.getSetup().getTargetOvers() != null && matchAllData.getSetup().getTargetRuns() != 0) {
							if(matchAllData.getSetup().getTargetOvers() != null && !matchAllData.getSetup().getTargetOvers().isEmpty()) {
								
								team_name = inning.getBatting_team().getTeamName1();
								summary = "NEED " + CricketFunctions.GetTargetData(matchAllData).getTargetRuns() + " RUNS TO WIN FROM " + CricketFunctions.GetTargetData(matchAllData).getTargetOvers() 
										+ " OVERS" + (matchAllData.getSetup().getTargetType() != null && !matchAllData.getSetup().getTargetType().isEmpty() ? " " + matchAllData.getSetup().getTargetType() : "");
							}
						}else {
							team_name = inning.getBatting_team().getTeamName1();
							summary = "NEED " + CricketFunctions.GetTargetData(matchAllData).getTargetRuns() + " RUNS TO WIN FROM " + CricketFunctions.GetTargetData(matchAllData).getTargetOvers() + " OVERS";
						}
					}
					break;
				}
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
							+ Constants.BAN_AFG_SERIES_LOGO + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges02*TEXTURE*IMAGE SET "
							+ Constants.BAN_AFG_SERIES_LOGO + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
						+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BandsAll$img_Base1"
						+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.ACC: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
							+ Constants.ACC_FLAG + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
							+ Constants.AFG_SERIES_BADGES + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					break;
				}

				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll"
						+ "*ACTIVE SET 1\0",print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$Info01"
						+ "*GEOM*TEXT SET " + "" + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$Info02"
						+ "*GEOM*TEXT SET " + " " + "\0",print_writers);

				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$group$Info03"
						+ "*GEOM*TEXT SET " + team_name + " " + summary + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$group$Info04"
						+ "*GEOM*TEXT SET " + "" + "\0",print_writers);
				
				break;
			case "Control_Shift_R":
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$Select*FUNCTION*Omo*vis_con SET 0\0",print_writers);

				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll"
						+ "*ACTIVE SET 1\0",print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$Info01"
						+ "*GEOM*TEXT SET " + "" + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$Info02"
						+ "*GEOM*TEXT SET " + " " + "\0",print_writers);

				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$group$"
						+ "Info04*GEOM*TEXT SET " + "" + "\0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
							+ Constants.BAN_AFG_SERIES_LOGO + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges02*TEXTURE*IMAGE SET "
							+ Constants.BAN_AFG_SERIES_LOGO + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
						+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BandsAll$img_Base1"
						+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.ACC: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
							+ Constants.ACC_FLAG + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
							+ Constants.AFG_SERIES_BADGES + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					break;
				}
				
				String matchResult = null;
				matchResult = CricketFunctions.GenerateMatchSummaryStatus(inning.getInningNumber(), matchAllData, CricketUtil.FULL, "", 
						config.getBroadcaster(), false).getTargetOrResult().toUpperCase();
				
				if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.SUPER_OVER)) {
					if(matchResult.contains("tied")) {
						switch (config.getBroadcaster().toUpperCase()) {
						case Constants.PAK_U19:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
								+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + "EVENT" + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BandsAll$img_Base1"
								+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + "PAK" + "\0",print_writers);
							break;
						case Constants.ACC: 
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
									+ Constants.ACC_FLAG + "TLogo" + "\0",print_writers);
							break;
						case Constants.AFG_SERIES:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
									+ Constants.AFG_SERIES_BADGES + "EVENT" + "\0",print_writers);
							break;
						}
						
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$group$"
								+ "Info03*GEOM*TEXT SET " + "SUPER OVER TIED, WINNER WILL BE DECIDED BY ANOTHER SUPER OVER" + "\0",print_writers);
					}else {
						if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.SUPER_OVER)) {
							if(CricketFunctions.GetTargetData(matchAllData).getRemaningRuns() <= 0) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$group$"
										+ "Info03*GEOM*TEXT SET " + matchAllData.getMatch().getInning().get(1).getBatting_team().getTeamName1() + " WIN THE SUPER OVER" + "\0",print_writers);
								
							}else if(matchAllData.getMatch().getInning().get(1).getTotalWickets() >= 10 || 
									matchAllData.getMatch().getInning().get(1).getTotalOvers() >= matchAllData.getSetup().getMaxOvers()) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$group$Info03"
										+ "*GEOM*TEXT SET " + matchAllData.getMatch().getInning().get(1).getBatting_team().getTeamName1() + " WIN THE SUPER OVER" + "\0",print_writers);
							}
							
							switch (config.getBroadcaster().toUpperCase()) {
							case Constants.PAK_U19:
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + matchAllData.getMatch().getInning().get(1).getBatting_team().getTeamBadge() + "\0",print_writers);
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BandsAll$img_Base1"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + matchAllData.getMatch().getInning().get(1).getBatting_team().getTeamBadge() + "\0",print_writers);
								break;
							case Constants.ACC: 
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
										+ Constants.ACC_FLAG + matchAllData.getMatch().getInning().get(1).getBatting_team().getTeamBadge() + "\0",print_writers);
								break;
							case Constants.AFG_SERIES:
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
										+ Constants.AFG_SERIES_BADGES + matchAllData.getMatch().getInning().get(1).getBatting_team().getTeamBadge() + "\0",print_writers);
								break;
							}
						}else {
							for(Team tm : cricketService.getTeams()) {
								if(matchResult.contains(tm.getTeamName1())) {
									switch (config.getBroadcaster().toUpperCase()) {
									case Constants.PAK_U19:
										CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
											+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + tm.getTeamBadge() + "\0",print_writers);
										CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BandsAll$img_Base1"
											+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + tm.getTeamBadge() + "\0",print_writers);
										break;
									case Constants.ACC: 
										CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
												+ Constants.ACC_FLAG + tm.getTeamBadge() + "\0",print_writers);
										break;
									case Constants.AFG_SERIES:
										CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
												+ Constants.AFG_SERIES_BADGES + tm.getTeamBadge() + "\0",print_writers);
										break;
									}
								}
							}
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$group$Info03"
									+ "*GEOM*TEXT SET " + matchResult.split("WIN")[0] + "WIN" + matchResult.split("WIN")[1] + "\0",print_writers);
						}
					}
				}else {
					if(matchResult.contains("tied")) {
						switch (config.getBroadcaster().toUpperCase()) {
						case Constants.BAN_AFG_SERIES: case Constants.WCL:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
									+ Constants.BAN_AFG_SERIES_LOGO + "EVENT" + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges02*TEXTURE*IMAGE SET "
									+ Constants.BAN_AFG_SERIES_LOGO + "EVENT" + "\0",print_writers);
							break;
						case Constants.PAK_U19:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
								+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + "EVENT" + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BandsAll$img_Base1"
								+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + "PAK" + "\0",print_writers);
							break;
						case Constants.ACC: 
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
									+ Constants.ACC_FLAG + "TLogo" + "\0",print_writers);
							break;
						case Constants.AFG_SERIES:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
									+ Constants.AFG_SERIES_BADGES + "TLogo" + "\0",print_writers);
							break;
						}
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$group$Info03"
								+ "*GEOM*TEXT SET " + "MATCH TIED, WINNER WILL BE DECIDED BY SUPER OVER" + "\0",print_writers);
					}else {
						for(Team tm : cricketService.getTeams()) {
							if(matchResult.contains(tm.getTeamName1())) {
								switch (config.getBroadcaster().toUpperCase()) {
								case Constants.BAN_AFG_SERIES: case Constants.WCL:
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
											+ Constants.BAN_AFG_SERIES_LOGO + tm.getTeamBadge() + "\0",print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges02*TEXTURE*IMAGE SET "
											+ Constants.BAN_AFG_SERIES_LOGO + tm.getTeamBadge() + "\0",print_writers);
									break;
								case Constants.PAK_U19:
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
										+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + tm.getTeamBadge() + "\0",print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BandsAll$img_Base1"
										+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + tm.getTeamBadge() + "\0",print_writers);
									break;
								case Constants.ACC: 
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
											+ Constants.ACC_FLAG + tm.getTeamBadge() + "\0",print_writers);
									break;
								case Constants.AFG_SERIES:
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges*TEXTURE*IMAGE SET "
											+ Constants.AFG_SERIES_BADGES + tm.getTeamBadge() + "\0",print_writers);
									break;
								}	
							}
						}
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$group$Info03"
								+ "*GEOM*TEXT SET " + matchResult.split("WIN")[0] + "WIN" + matchResult.split("WIN")[1] + "\0",print_writers);
					}
				}
				break;
			case "Control_Shift_J":
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 3 \0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					if(performanceBug.getSponsor() != null) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2*TEXTURE*IMAGE SET "
								+ Constants.BAN_AFG_SERIES_BASE2 + performanceBug.getSponsor() + " \0",print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2*TEXTURE*IMAGE SET "
								+ Constants.BAN_AFG_SERIES_BASE2 + "EVENT" + " \0",print_writers);
					}
					break;
				case Constants.ACC: case Constants.PAK_U19:
					if(bug.getSponsor() != null) {	
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
								+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + performanceBug.getSponsor() + " \0",print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
								+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + "TLogo_White" + " \0",print_writers);
					}
					break;
				}
				
				if(performanceBug.getPlayerName() != null) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info01*GEOM*TEXT SET "
							+ performanceBug.getPlayerName() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info02*GEOM*TEXT SET "
							+ "" + "\0",print_writers);
				}else {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info01*GEOM*TEXT SET "
							+ "" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info02*GEOM*TEXT SET "
							+ "" + "\0",print_writers);
				}
				
				if(performanceBug.getSubheader() != null) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03*GEOM*TEXT SET "
							+ performanceBug.getSubheader() + "\0",print_writers);				
				}else {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03*GEOM*TEXT SET "
							+ "" + "\0",print_writers);
				}
				
				if(performanceBug.getScore() != null) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$Info04*GEOM*TEXT SET "
							+ performanceBug.getScore() + "\0",print_writers);
				}else {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$Info04*GEOM*TEXT SET "
							+ "" + "\0",print_writers);
				}
				
				if(performanceBug.getText4() != null) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$Info05*GEOM*TEXT SET "
							+ performanceBug.getText4() + "\0",print_writers);
				}else {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$Info05*GEOM*TEXT SET "
							+ "" + "\0",print_writers);
				}
				
				break;
			case "Control_Shift_U":
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$band$img_Text2$txt_Header*GEOM*TEXT SET " + battingCard.getPlayer().getTicker_name() + "\0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$band$img_Text2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_TEXT2 + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$band$img_Base2*TEXTURE*IMAGE SET "+Constants.BAN_AFG_SERIES_BASE2 + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges02*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_FLAG + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$base$img_Base1*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_BASE1 + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$base$img_Base2*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_BASE2 + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.ACC: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$select_Flag*FUNCTION*Omo*vis_con SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET " 
							+ Constants.ACC_FLAG + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					break;
				}
				
				switch (whatToProcess.split(",")[3].toUpperCase()) {
				case "STRIKERATE":
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Sub_Header$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET " + "STRIKE RATE"+"\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " + 
							CricketFunctions.generateStrikeRate(battingCard.getRuns(), battingCard.getBalls(), 1) + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET \0",print_writers);
					break;
				case "SCORE":
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Sub_Header$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET " + battingCard.getBalls() + 
							" BALL" + CricketFunctions.Plural(battingCard.getBalls()).toUpperCase()+"\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
							+ (battingCard.getStatus().equalsIgnoreCase(CricketUtil.NOT_OUT) ? battingCard.getRuns() + "*" : battingCard.getRuns()) + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " + ""+"\0",print_writers);
					break;
				case "BOUNDARY":
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Sub_Header$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET FOURS/SIXES \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " + 
							battingCard.getFours() + "/" + battingCard.getSixes()+"\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " + "" + "\0",print_writers);
					break;
				case "BOUNDARY_PERCENT":
				    int fours = battingCard.getFours();
				    int sixes = battingCard.getSixes();
				    int totalRuns = battingCard.getRuns();
				    int boundaryRuns = (fours * 4) + (sixes * 6);
				    double boundaryPercent = 0;
				    if (totalRuns > 0) {
				        boundaryPercent = (boundaryRuns * 100.0) / totalRuns;
				    }
				    
				    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Sub_Header$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET BOUNDARY % \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " + 
							String.format("%.0f", boundaryPercent) +"\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " + "" + "\0",print_writers);
				    break;
				}
				break;
			case "Control_Shift_V":
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$band$img_Text2$txt_Header*GEOM*TEXT SET " + bowlingCard.getPlayer().getTicker_name() + "\0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$band$img_Text2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_TEXT2 + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$band$img_Base2*TEXTURE*IMAGE SET "+Constants.BAN_AFG_SERIES_BASE2 + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges02*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_FLAG + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$base$img_Base1*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_BASE1 + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$base$img_Base2*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_BASE2 + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.ACC: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$select_Flag*FUNCTION*Omo*vis_con SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					break;
				}
				
				switch (whatToProcess.split(",")[3].toUpperCase()) {
				case "ECONOMY":
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Sub_Header$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET " + "ECONOMY" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " + 
							bowlingCard.getEconomyRate() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET \0",print_writers);
					break;
				case "FIGURE":
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Sub_Header$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET " + "THIS MATCH"+"\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Seperator*ACTIVE SET 1\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " + 
							bowlingCard.getWickets() +"-"+ bowlingCard.getRuns() + "\0",print_writers);
					if(bowlingCard.getOvers() == 0 && bowlingCard.getBalls() >= 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " + 
								CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + " OVERS" + "\0",print_writers);
					}else if(bowlingCard.getOvers() == 1 && bowlingCard.getBalls() == 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " + 
								CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + " OVER" + "\0",print_writers);
					}else if(bowlingCard.getOvers() == 1 && bowlingCard.getBalls() > 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " + 
								CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + " OVERS" + "\0",print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " + 
								CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + " OVERS" + "\0",print_writers);
					}
					break;
				case "DOT_PERCENT":
				    String[] Count = CricketFunctions.getScoreTypeData(CricketUtil.BOWLER, matchAllData, inning.getInningNumber(),
				            bowlingCard.getPlayerId(),"-",matchAllData.getEventFile().getEvents()).split("-");
				    int dotBalls = Integer.parseInt(Count[0]);
				    int totalBallsBowled = (bowlingCard.getOvers() * 6) + bowlingCard.getBalls();
				    double dotPercent = 0;
				    if (totalBallsBowled > 0) {
				        dotPercent = (dotBalls * 100.0) / totalBallsBowled;
				    }
				    
				    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Sub_Header$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET DOT BALL % \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " + 
							String.format("%.0f", dotPercent) + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET \0",print_writers);
				    break;
				}
				break;
			case "Shift_O":
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*TRANSFORMATION*POSITION*Y SET 54.0\0",print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 0\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 3 \0",print_writers);

				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info01"
						+ "*GEOM*TEXT SET " + battingCard.getPlayer().getTicker_name() + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info02"
						+ "*GEOM*TEXT SET " + "" + "\0",print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
						+ "Info04*GEOM*TEXT SET " + battingCard.getRuns() + " (" + battingCard.getBalls() + ")" + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
						+ "Info05*GEOM*TEXT SET " + " " + "\0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
							+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base1"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.ACC: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header*TRANSFORMATION*POSITION*Y SET 39.7\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$Select*FUNCTION*Omo*vis_con SET 1\0",print_writers);
					switch(matchAllData.getSetup().getMatchType()) {
					case "TEST":
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$All$Data$Info02*GEOM*TEXT SET " 
								+ (inning.getInningNumber() == 1 ? "1st INNINGS" : inning.getInningNumber() == 2 ? "1st INNINGS" : "2nd INNINGS") + "\0",print_writers);
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$All$Data$Info02*GEOM*TEXT SET " 
								+ matchAllData.getSetup().getMatchIdent() + "\0",print_writers);
						break;
					}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				}
				
				if(battingCard.getHowOut().equalsIgnoreCase(CricketUtil.RUN_OUT)) {
					if(battingCard.getWasHowOutFielderSubstitute() != null && battingCard.getWasHowOutFielderSubstitute().equalsIgnoreCase(CricketUtil.YES)) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03"
								+ "*GEOM*TEXT SET " + "run out " + " (sub - " + battingCard.getHowOutFielder().getTicker_name() + ")" + "\0",print_writers);
					} else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03"
								+ "*GEOM*TEXT SET " + "run out (" + battingCard.getHowOutFielder().getTicker_name() + ")" + "\0",print_writers);
					}
				}else if(battingCard.getHowOut().equalsIgnoreCase(CricketUtil.STUMPED)) {
					if(battingCard.getWasHowOutFielderSubstitute() != null && battingCard.getWasHowOutFielderSubstitute().equalsIgnoreCase(CricketUtil.YES)) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03*GEOM*TEXT SET " 
								+ "st" +  " (sub - " + battingCard.getHowOutFielder().getTicker_name() + ")  b " + battingCard.getHowOutBowler().getTicker_name() + "\0",print_writers);
					} else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03*GEOM*TEXT SET "
								+ "st " + battingCard.getHowOutFielder().getTicker_name() + "  b " + battingCard.getHowOutBowler().getTicker_name() + "\0",print_writers);
					}
				}else if(battingCard.getHowOut().equalsIgnoreCase(CricketUtil.CAUGHT)) {
					if(battingCard.getWasHowOutFielderSubstitute() != null && battingCard.getWasHowOutFielderSubstitute().equalsIgnoreCase(CricketUtil.YES)) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03*GEOM*TEXT SET "
								+ "c" +  " (sub - " + battingCard.getHowOutFielder().getTicker_name() + ")  b " + battingCard.getHowOutBowler().getTicker_name() + "\0",print_writers);
					} else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03*GEOM*TEXT SET "
								+ "c " + battingCard.getHowOutFielder().getTicker_name() + "  b " + battingCard.getHowOutBowler().getTicker_name() + "\0",print_writers);
					}
				}else {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03*GEOM*TEXT SET "
								+ battingCard.getHowOutText() + "\0",print_writers);
				}
				
				break;
			case "Shift_F": case "Alt_b":
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*TRANSFORMATION*POSITION*Y SET 54.0\0",print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 0\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 3 \0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2*TEXTURE*IMAGE SET "
							+ Constants.BAN_AFG_SERIES_BASE2 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base1"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.ACC: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header*TRANSFORMATION*POSITION*Y SET 39.7\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$Select*FUNCTION*Omo*vis_con SET 1\0",print_writers);
					switch(matchAllData.getSetup().getMatchType()) {
					case "TEST":
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$All$Data$Info02*GEOM*TEXT SET " 
								+ (inning.getInningNumber() == 1 ? "1st INNINGS" : inning.getInningNumber() == 2 ? "1st INNINGS" : "2nd INNINGS") + "\0",print_writers);
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$All$Data$Info02*GEOM*TEXT SET " 
								+ matchAllData.getSetup().getMatchIdent() + "\0",print_writers);
						break;
					}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				}
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info01*GEOM*TEXT SET "
						+ battingCard.getPlayer().getTicker_name() + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info02*GEOM*TEXT SET "
						+ "" + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03*GEOM*TEXT SET "
						+ battingCard.getHowOutText() + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$Info04*GEOM*TEXT SET "
						+ battingCard.getRuns() + " (" + battingCard.getBalls() + ")" + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$Info05*GEOM*TEXT SET "
						+ " " + "\0",print_writers);				
				break;
			case "Alt_p":
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 0 \0",print_writers);

				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll"
						+ "*ACTIVE SET 1\0",print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$Info01"
						+ "*GEOM*TEXT SET " + "" + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$Info02"
						+ "*GEOM*TEXT SET "+ " " + "\0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Base2"
							+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + team.getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + team.getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges02"
							+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + team.getTeamBadge() + "\0",print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + team.getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BandsAll$img_Base1"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + team.getTeamBadge() + "\0",print_writers);
					break;
				case Constants.ACC: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + team.getTeamBadge() + "\0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$Select*FUNCTION*Omo*vis_con SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + team.getTeamBadge() + "\0",print_writers);
					break;
				}
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$group$"
						+ "Info03*GEOM*TEXT SET " + team.getTeamName1() + " WON THE TOSS & CHOSE TO " + whatToProcess.split(",")[2].split("-")[1] + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$group$"
						+ "Info04*GEOM*TEXT SET " + "" + "\0",print_writers);		
				break;
			case "Control_k":
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 3 \0",print_writers);

				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
							+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
						+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base1"
						+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
						+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.ACC: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header*TRANSFORMATION*POSITION*Y SET 39.7\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$Select*FUNCTION*Omo*vis_con SET 1\0",print_writers);
					switch(matchAllData.getSetup().getMatchType()) {
					case "TEST":
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$All$Data$Info02*GEOM*TEXT SET " 
								+ (inning.getInningNumber() == 1 ? "1st INNINGS" : inning.getInningNumber() == 2 ? "1st INNINGS" : "2nd INNINGS") + "\0",print_writers);
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$All$Data$Info02*GEOM*TEXT SET " 
								+ matchAllData.getSetup().getMatchIdent() + "\0",print_writers);
						break;
					}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				}
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
						+ "Info01*GEOM*TEXT SET " + "CURRENT" + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
						+ "Info02*GEOM*TEXT SET " + "P'SHIP" + "\0",print_writers);

				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
						+ "Info04*GEOM*TEXT SET " + (partnership.getPartnershipNumber()==0? "":partnership.getTotalRuns() + "* (" + partnership.getTotalBalls() + ")") 
						+ "\0",print_writers);

				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03"
						+ "*GEOM*TEXT SET " + partnership.getFirstPlayer().getTicker_name() + " " + (partnership.getPartnershipNumber()== 0 ? "" : partnership.getFirstBatterRuns()
						+ " ("+partnership.getFirstBatterBalls()+")") + "\0",print_writers);

				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$Info05"
						+ "*GEOM*TEXT SET " + partnership.getSecondPlayer().getTicker_name() + " " + (partnership.getPartnershipNumber()== 0 ? "" : partnership.getSecondBatterRuns()
						+ " ("+partnership.getSecondBatterBalls()+")") + "\0",print_writers);
				break;
			case "Control_y":

				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 3 \0",print_writers);

				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2*TEXTURE*IMAGE SET "
							+ Constants.BAN_AFG_SERIES_BASE2 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
						+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base1"
						+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
						+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.ACC: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header*TRANSFORMATION*POSITION*Y SET 39.7\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$Select*FUNCTION*Omo*vis_con SET 1\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$All$Data$Info02*GEOM*TEXT SET " 
							+ matchAllData.getSetup().getMatchIdent() + "\0",print_writers);
					
					if(whatToProcess.split(",")[3].equalsIgnoreCase("WITHOUT_SPONSOR")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 0\0",print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*TRANSFORMATION*POSITION*Y SET 78.0\0",print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 1\0",print_writers);
					}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor$Cola*TEXTURE*IMAGE SET " 
							+ Constants.AFG_SERIES_SPONSOR2 + "SuperCola" + " \0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				}
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info01"
						+ "*GEOM*TEXT SET " + inning.getBatting_team().getTeamName4() + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info02"
						+ "*GEOM*TEXT SET " + "" + "\0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
							+ "Info04*GEOM*TEXT SET " + CricketFunctions.getPowerPlayScore(inning, inning.getInningNumber(), "-", matchAllData) + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03"
							+ "*GEOM*TEXT SET "+ "POWERPLAY" + "\0",print_writers);
					break;
				case Constants.ACC: case Constants.PAK_U19:
					switch(matchAllData.getSetup().getMatchType()) {
					case CricketUtil.ODI: case CricketUtil.OD: 
						if(inning.getInningNumber()==1) {
							phaseWiseScore = IndexController.MatchStats.getHomeFirstPowerPlay().getTotalRuns()+"-"+IndexController.MatchStats.getHomeFirstPowerPlay().getTotalWickets()+","+
											 IndexController.MatchStats.getHomeSecondPowerPlay().getTotalRuns()+"-"+IndexController.MatchStats.getHomeSecondPowerPlay().getTotalWickets()+","
											 +IndexController.MatchStats.getHomeThirdPowerPlay().getTotalRuns()+"-"+IndexController.MatchStats.getHomeThirdPowerPlay().getTotalWickets();
						}else if(inning.getInningNumber()==2) {
							phaseWiseScore = IndexController.MatchStats.getAwayFirstPowerPlay().getTotalRuns()+"-"+IndexController.MatchStats.getAwayFirstPowerPlay().getTotalWickets()+","+
									 IndexController.MatchStats.getAwaySecondPowerPlay().getTotalRuns()+"-"+IndexController.MatchStats.getAwaySecondPowerPlay().getTotalWickets()+","
									 +IndexController.MatchStats.getAwayThirdPowerPlay().getTotalRuns()+"-"+IndexController.MatchStats.getAwayThirdPowerPlay().getTotalWickets();
						}
						
						
						if(whatToProcess.split(",")[2].equalsIgnoreCase("p1")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03"
									+ "*GEOM*TEXT SET " + "POWERPLAY 1" + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
									+ "Info04*GEOM*TEXT SET " + phaseWiseScore.split(",")[0] + "\0",print_writers);
							
						}else if(whatToProcess.split(",")[2].equalsIgnoreCase("p2")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03"
									+ "*GEOM*TEXT SET " + "POWERPLAY 2" + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
									+ "Info04*GEOM*TEXT SET " + phaseWiseScore.split(",")[1] + "\0",print_writers);
							
						}else if(whatToProcess.split(",")[2].equalsIgnoreCase("p3")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03"
									+ "*GEOM*TEXT SET " + "POWERPLAY 3" + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
									+ "Info04*GEOM*TEXT SET " + phaseWiseScore.split(",")[2] + "\0",print_writers);	
						}
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03"
								+ "*GEOM*TEXT SET " + "POWERPLAY" + "\0",print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
								+ "Info04*GEOM*TEXT SET " + CricketFunctions.getPowerPlayScore(inning, inning.getInningNumber(), "-", matchAllData) + "\0",print_writers);
						break;
					}
					break;
				case Constants.AFG_SERIES: 
					switch(matchAllData.getSetup().getMatchType()) {
					case CricketUtil.ODI: 
						if(inning.getInningNumber()==1) {
							phaseWiseScore = IndexController.MatchStats.getHomeFirstPowerPlay().getTotalRuns()+"-"+IndexController.MatchStats.getHomeFirstPowerPlay().getTotalWickets()+","+
											 IndexController.MatchStats.getHomeSecondPowerPlay().getTotalRuns()+"-"+IndexController.MatchStats.getHomeSecondPowerPlay().getTotalWickets()+","
											 +IndexController.MatchStats.getHomeThirdPowerPlay().getTotalRuns()+"-"+IndexController.MatchStats.getHomeThirdPowerPlay().getTotalWickets();
						}else if(inning.getInningNumber()==2) {
							phaseWiseScore = IndexController.MatchStats.getAwayFirstPowerPlay().getTotalRuns()+"-"+IndexController.MatchStats.getAwayFirstPowerPlay().getTotalWickets()+","+
									 IndexController.MatchStats.getAwaySecondPowerPlay().getTotalRuns()+"-"+IndexController.MatchStats.getAwaySecondPowerPlay().getTotalWickets()+","
									 +IndexController.MatchStats.getAwayThirdPowerPlay().getTotalRuns()+"-"+IndexController.MatchStats.getAwayThirdPowerPlay().getTotalWickets();
						}
						
						
						if(whatToProcess.split(",")[2].equalsIgnoreCase("p1")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03"
									+ "*GEOM*TEXT SET " + "POWERPLAY 1" + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
									+ "Info04*GEOM*TEXT SET " + phaseWiseScore.split(",")[0] + "\0",print_writers);
							
						}else if(whatToProcess.split(",")[2].equalsIgnoreCase("p2")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03"
									+ "*GEOM*TEXT SET " + "POWERPLAY 2" + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
									+ "Info04*GEOM*TEXT SET " + phaseWiseScore.split(",")[1] + "\0",print_writers);
							
						}else if(whatToProcess.split(",")[2].equalsIgnoreCase("p3")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03"
									+ "*GEOM*TEXT SET " + "POWERPLAY 3" + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
									+ "Info04*GEOM*TEXT SET " + phaseWiseScore.split(",")[2] + "\0",print_writers);	
						}
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03"
								+ "*GEOM*TEXT SET " + "POWERPLAY" + "\0",print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
								+ "Info04*GEOM*TEXT SET " + CricketFunctions.getPowerPlayScore(inning, inning.getInningNumber(), "-", matchAllData) + "\0",print_writers);
						break;
					}
					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03"
							+ "*GEOM*TEXT SET " + "POWERPLAY" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
							+ "Info04*GEOM*TEXT SET " + CricketFunctions.getPowerPlayScore(inning, inning.getInningNumber(), "-", matchAllData) + "\0",print_writers);
					break;
				}

				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
						+ "Info05*GEOM*TEXT SET " + "" + "\0",print_writers);
				break;
			case "k":
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 0\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$Select*FUNCTION*Omo*vis_con SET 0\0",print_writers);
				
				if (bug.getText1() != null && bug.getText2() != null && bug.getText3() != null && bug.getText4() != null) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 3 \0",print_writers);
					
					switch (config.getBroadcaster().toUpperCase()) {
					case Constants.BAN_AFG_SERIES: case Constants.WCL:
						if(bug.getSponsor() != null) {	
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + bug.getSponsor() + " \0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + "EVENT" + " \0",print_writers);
						}
						break;
					case Constants.PAK_U19:
						if(bug.getSponsor() != null) {	
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + bug.getSponsor() + " \0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base1"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + bug.getSponsor() + " \0",print_writers);
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + bug.getSponsor() + " \0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + "EVENT" + " \0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base1"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + "PAK" + " \0",print_writers);
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + "PAK" + " \0",print_writers);
						}
						break;

					case Constants.ACC: 
						if(bug.getSponsor() != null) {	
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + bug.getSponsor() + " \0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + "TLogo_White" + " \0",print_writers);
						}
						break;
					case Constants.AFG_SERIES:
						if(bug.getSponsor() != null) {	
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + bug.getSponsor() + " \0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + "EVENT_WHITE" + " \0",print_writers);
						}
						break;
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "Info01*GEOM*TEXT SET " + bug.getText1() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "Info02*GEOM*TEXT SET " + "" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "Info03*GEOM*TEXT SET " + bug.getText3() + "\0",print_writers);

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "group$Info04*GEOM*TEXT SET " + bug.getText2() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "group$Info05*GEOM*TEXT SET " + bug.getText4() + "\0",print_writers);

				}else if (bug.getText1() != null && bug.getText2() != null && bug.getText3() != null) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 3 \0",print_writers);
					
					switch (config.getBroadcaster().toUpperCase()) {
					case Constants.BAN_AFG_SERIES: case Constants.WCL:
						if(bug.getSponsor() != null) {	
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + bug.getSponsor() + " \0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + "EVENT" + " \0",print_writers);
						}
						break;
					case Constants.PAK_U19:
						if(bug.getSponsor() != null) {	
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + bug.getSponsor() + " \0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base1"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + bug.getSponsor() + " \0",print_writers);
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + bug.getSponsor() + " \0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + "EVENT" + " \0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base1"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + "PAK" + " \0",print_writers);
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + "PAK" + " \0",print_writers);
						}
						break;
					case Constants.ACC:
						if(bug.getSponsor() != null) {	
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + bug.getSponsor() + " \0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + "TLogo_White" + " \0",print_writers);
						}
						break;
					case Constants.AFG_SERIES:
						if(bug.getSponsor() != null) {	
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + bug.getSponsor() + " \0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + "EVENT_WHITE" + " \0",print_writers);
						}
						break;
					}

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "Info01*GEOM*TEXT SET " + bug.getText1() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "Info02*GEOM*TEXT SET " + "" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "Info03*GEOM*TEXT SET " + bug.getText3() + "\0",print_writers);

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "group$Info04*GEOM*TEXT SET " + bug.getText2() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "group$Info05*GEOM*TEXT SET " + "" + "\0",print_writers);

				} else if (bug.getText1() != null && bug.getText2() != null) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 3 \0",print_writers);
					
					switch (config.getBroadcaster().toUpperCase()) {
					case Constants.BAN_AFG_SERIES: case Constants.WCL:
						if(bug.getSponsor() != null) {	
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + bug.getSponsor() + " \0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + "EVENT" + " \0",print_writers);
						}
						break;
					case Constants.PAK_U19:
						if(bug.getSponsor() != null) {	
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + bug.getSponsor() + " \0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base1"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + bug.getSponsor() + " \0",print_writers);
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + bug.getSponsor() + " \0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + "EVENT" + " \0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base1"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + "PAK" + " \0",print_writers);
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + "PAK" + " \0",print_writers);
						}
						break;
					case Constants.ACC: 
						if(bug.getSponsor() != null) {	
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + bug.getSponsor() + " \0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + "TLogo_White" + " \0",print_writers);
						}
						break;
					case Constants.AFG_SERIES:
						if(bug.getSponsor() != null) {	
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + bug.getSponsor() + " \0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + "EVENT_WHITE" + " \0",print_writers);
						}
						break;
					}

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "Info01*GEOM*TEXT SET "+ bug.getText1() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "Info02*GEOM*TEXT SET "+ "" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "Info03*GEOM*TEXT SET "+ bug.getText2() + "\0",print_writers);

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "group$Info04*GEOM*TEXT SET " + "" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "group$Info05*GEOM*TEXT SET " + "" + "\0",print_writers);

				}  else if (bug.getText1() != null && bug.getText2() == null) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
					
					switch (config.getBroadcaster().toUpperCase()) {
					case Constants.BAN_AFG_SERIES: case Constants.WCL:
						if(bug.getSponsor() != null) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + bug.getSponsor() + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + bug.getSponsor() + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges02"
									+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + bug.getSponsor() + "\0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + "EVENT" + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + "EVENT" + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges02"
									+ "*TEXTURE*IMAGE SET "+ Constants.BAN_AFG_SERIES_LOGO + "EVENT" + "\0",print_writers);
						}
						break;
					case Constants.PAK_U19:
						if(bug.getSponsor() != null) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + bug.getSponsor() + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BandsAll$img_Base1"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + bug.getSponsor() + "\0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + "EVENT" + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BandsAll$img_Base1"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + "PAK" + "\0",print_writers);
						}
						break;
					case Constants.ACC: 
						if(bug.getSponsor() != null) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + bug.getSponsor() + "\0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + "TLogo_White" + "\0",print_writers);
						}
						break;
					case Constants.AFG_SERIES:
						if(bug.getSponsor() != null) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + bug.getSponsor() + "\0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + "EVENT_WHITE" + "\0",print_writers);
						}
						break;
					}

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$"
							+ "Info01*GEOM*TEXT SET " + bug.getText1() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$"
							+ "Info02*GEOM*TEXT SET " + "" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$"
							+ "group$Info03*GEOM*TEXT SET " + "" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$"
							+ "group$Info04*GEOM*TEXT SET "+ "" + "\0",print_writers);

				}else {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 0 \0",print_writers);

					switch (config.getBroadcaster().toUpperCase()) {
					case Constants.BAN_AFG_SERIES: case Constants.WCL:
						if(bug.getSponsor() != null) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + bug.getSponsor() + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + bug.getSponsor() + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges02"
									+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + bug.getSponsor() + "\0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + "EVENT" + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + "EVENT" + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges02"
									+ "*TEXTURE*IMAGE SET "+ Constants.BAN_AFG_SERIES_LOGO + "EVENT" + "\0",print_writers);
						}
						break;
					case Constants.PAK_U19:
						if(bug.getSponsor() != null) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + bug.getSponsor() + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BandsAll$img_Base1"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + bug.getSponsor() + "\0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + "EVENT" + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BandsAll$img_Base1"
									+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + "PAK" + "\0",print_writers);
						}
						break;
					case Constants.ACC: 
						if(bug.getSponsor() != null) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + bug.getSponsor() + "\0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + "TLogo_White" + "\0",print_writers);
						}
						break;
					case Constants.AFG_SERIES:
						if(bug.getSponsor() != null) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + bug.getSponsor() + "\0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
									+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + "EVENT_WHITE" + "\0",print_writers);
						}
						break;
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$"
							+ "Info01*GEOM*TEXT SET " + bug.getText2() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$"
							+ "Info02*GEOM*TEXT SET " + "" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$"
							+ "group$Info03*GEOM*TEXT SET " + "" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$"
							+ "group$Info04*GEOM*TEXT SET " + "" + "\0",print_writers);
				}
				break;
			case "y":
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 3 \0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*TRANSFORMATION*POSITION*Y SET 54.0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
							+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base1"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.ACC: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header*TRANSFORMATION*POSITION*Y SET 39.7\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$Select*FUNCTION*Omo*vis_con SET 1\0",print_writers);
					switch(matchAllData.getSetup().getMatchType()) {
					case "TEST":
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$All$Data$Info02*GEOM*TEXT SET " 
								+ (inning.getInningNumber() == 1 ? "1st INNINGS" : inning.getInningNumber() == 2 ? "1st INNINGS" : "2nd INNINGS") + "\0",print_writers);
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$All$Data$Info02*GEOM*TEXT SET " 
								+ matchAllData.getSetup().getMatchIdent() + "\0",print_writers);
						break;
					}
					
					if(whatToProcess.split(",")[3].equalsIgnoreCase("without")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 0\0",print_writers);
					}else if(whatToProcess.split(",")[3].equalsIgnoreCase("Ziyafat")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*TRANSFORMATION*POSITION*Y SET 78.0\0",print_writers);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 1\0",print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor$Cola*TEXTURE*IMAGE SET " 
								+ Constants.AFG_SERIES_SPONSOR + whatToProcess.split(",")[3].toUpperCase() + " \0",print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*TRANSFORMATION*POSITION*Y SET 71.0\0",print_writers);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 4\0",print_writers);
//						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor$Cola*TEXTURE*IMAGE SET " 
//								+ Constants.AFG_SERIES_SPONSOR + whatToProcess.split(",")[3].toUpperCase() + " \0",print_writers);
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				}
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp"
						+ "$group$Info04*GEOM*TEXT SET " + battingCard.getRuns() + (battingCard.getStatus().equalsIgnoreCase(CricketUtil.NOT_OUT) ? "* " : " ") 
						+ "(" + battingCard.getBalls() + ")" + "\0",print_writers);

				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
						+ "Info01*GEOM*TEXT SET " + battingCard.getPlayer().getTicker_name() + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
						+ "Info02*GEOM*TEXT SET " + " " + "\0",print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
						+ "Info03*GEOM*TEXT SET " + "4s: " + battingCard.getFours() + " 6s: " + battingCard.getSixes() + "\0",print_writers);
				
				if(matchAllData.getSetup().getMatchType().equalsIgnoreCase("TEST")) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "group$Info05*GEOM*TEXT SET \0",print_writers);
				}else {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "group$Info05*GEOM*TEXT SET " + "S/R: " + battingCard.getStrikeRate() + "\0",print_writers);
				}
				break;
			case "g":
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll"
						+ "*ACTIVE SET 1\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 0 \0",print_writers);

				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$Info01"
						+ "*GEOM*TEXT SET " + bowlingCard.getPlayer().getTicker_name() + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$Info02"
						+ "*GEOM*TEXT SET " + " " + "\0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*TRANSFORMATION*POSITION*Y SET 47.0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 0\0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Base2"
							+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges02"
							+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BandsAll$img_Base1"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.ACC: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header*TRANSFORMATION*POSITION*Y SET 31.7\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$Select*FUNCTION*Omo*vis_con SET 1\0",print_writers);
					switch(matchAllData.getSetup().getMatchType()) {
					case "TEST":
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$All$Data$Info02*GEOM*TEXT SET " 
								+ (inning.getInningNumber() == 1 ? "1st INNINGS" : inning.getInningNumber() == 2 ? "1st INNINGS" : "2nd INNINGS") + "\0",print_writers);
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$All$Data$Info02*GEOM*TEXT SET " 
								+ matchAllData.getSetup().getMatchIdent() + "\0",print_writers);
						break;
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*TRANSFORMATION*POSITION*Y SET 70.0\0",print_writers);
					if(whatToProcess.split(",")[3].equalsIgnoreCase("WITHOUT_SPONSOR")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 0\0",print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 1\0",print_writers);
					}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor$Cola*TEXTURE*IMAGE SET " 
							+ Constants.AFG_SERIES_SPONSOR + "KHALIS" + " \0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$BugLogo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					break;
				}

				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$group"
						+ "$Info03*GEOM*TEXT SET " + bowlingCard.getWickets() + "-" + bowlingCard.getRuns() + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Single$All$DataGrpAll$PlayerNameGrp$group"
						+ "$Info04*GEOM*TEXT SET " + CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + "\0",print_writers);
				
				break;
			case "h":
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 3 \0",print_writers);

				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*TRANSFORMATION*POSITION*Y SET 54.0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 1\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor$Cola*TEXTURE*IMAGE SET " 
							+ Constants.BAN_AFG_SERIES_SPONSOR + "BNW" + "\0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
							+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base1"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.ACC: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header*TRANSFORMATION*POSITION*Y SET 39.7\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$Select*FUNCTION*Omo*vis_con SET 1\0",print_writers);
					switch(matchAllData.getSetup().getMatchType()) {
					case "TEST":
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$All$Data$Info02*GEOM*TEXT SET " 
								+ (inning.getInningNumber() == 1 ? "1st INNINGS" : inning.getInningNumber() == 2 ? "1st INNINGS" : "2nd INNINGS") + "\0",print_writers);
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$All$Data$Info02*GEOM*TEXT SET " 
								+ matchAllData.getSetup().getMatchIdent() + "\0",print_writers);
						break;
					}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					
					switch(whatToProcess.split(",")[2].toUpperCase()) {
					case "WITHOUT_SPONSOR":
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 0\0",print_writers);
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*TRANSFORMATION*POSITION*Y SET 78.0\0",print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 1\0",print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor$Cola*TEXTURE*IMAGE SET " 
								+ Constants.AFG_SERIES_SPONSOR2 + "SuperCola" + " \0",print_writers);
						break;
					}
					break;
				}
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
						+ "Info03*GEOM*TEXT SET HIGHLIGHTS\0",print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
						+ "Info04*GEOM*TEXT SET " + CricketFunctions.getTeamScore(inning, "-", false) + " (" + CricketFunctions.OverBalls(inning.getTotalOvers(), 
								inning.getTotalBalls()) + ")" + "\0",print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
						+ "Info01*GEOM*TEXT SET " + inning.getBatting_team().getTeamName4() + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
						+ "Info02*GEOM*TEXT SET " + "" + "\0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
						+ "group$Info05*GEOM*TEXT SET " + " " + "\0",print_writers);
					
				break;
			case "Shift_F4":
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Sponsor$Sponsor*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 3 \0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
							+ "*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_FLAG + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base1"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE1 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$BandsAll$img_Base2"
							+ "*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.ACC: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header*TRANSFORMATION*POSITION*Y SET 39.7\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$Select*FUNCTION*Omo*vis_con SET 1\0",print_writers);
					switch(matchAllData.getSetup().getMatchType()) {
					case "TEST":
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$All$Data$Info02*GEOM*TEXT SET " 
								+ (inning.getInningNumber() == 1 ? "1st INNINGS" : inning.getInningNumber() == 2 ? "1st INNINGS" : "2nd INNINGS") + "\0",print_writers);
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Bug_Header$All$Data$Info02*GEOM*TEXT SET " 
								+ matchAllData.getSetup().getMatchIdent() + "\0",print_writers);
						break;
					}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$Logo$img_Badges"
							+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
					break;
				}
				
				if(partnership.getPartnershipNumber() == 0) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03"
							+ "*GEOM*TEXT SET \0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
							+ "Info04*GEOM*TEXT SET " + (partnership.getPartnershipNumber() == inning.getPartnerships().size()? "*" :"") + "\0",print_writers);
						
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info01"
							+ "*GEOM*TEXT SET " + partnership.getFirstPlayer().getTicker_name() + " &" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info02"
							+ "*GEOM*TEXT SET " + partnership.getSecondPlayer().getTicker_name() + "\0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
							+ "Info05*GEOM*TEXT SET " + " " + "\0",print_writers);
					
				}else {
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "Info01*GEOM*TEXT SET " + CricketFunctions.ordinal(partnership.getPartnershipNumber()) + " WICKET" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$"
							+ "Info02*GEOM*TEXT SET " + "P'SHIP" + "\0",print_writers);

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$"
							+ "Info04*GEOM*TEXT SET " + partnership.getTotalRuns() + "" + (partnership.getPartnershipNumber() == inning.getPartnerships().size() ? "*" : "") 
							+ " (" + partnership.getTotalBalls() + ")" + "\0",print_writers);

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$Info03"
							+ "*GEOM*TEXT SET " + partnership.getFirstPlayer().getTicker_name() + " " + (partnership.getPartnershipNumber()== 0 ? "" : partnership.getFirstBatterRuns()
							+ " ("+partnership.getFirstBatterBalls()+")") + "\0",print_writers);

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select$Double$All$DataGrpAll$PlayerNameGrp$group$Info05"
							+ "*GEOM*TEXT SET " + partnership.getSecondPlayer().getTicker_name() + " " + (partnership.getPartnershipNumber()== 0 ? "" : partnership.getSecondBatterRuns()
							+ " ("+partnership.getSecondBatterBalls()+")") + "\0",print_writers);
				}
				break;
			}
			break;
		case Constants.TRI_SERIES:  case Constants.MT20: case Constants.TG20: case Constants.APLT20: case Constants.TEST_T20: case Constants.ILT20:
			String logoPath, base1Path, base2Path,text1Path,text2Path;
			if (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES)) {
			    logoPath = Constants.TRI_SERIES_LOGO;
			    base1Path = Constants.TRI_SERIES_BASE1;
			    base2Path = Constants.TRI_SERIES_BASE2;
			    text1Path = Constants.TRI_SERIES_TEXT1;
			    text2Path = Constants.TRI_SERIES_TEXT2;
			}else if (config.getBroadcaster().equalsIgnoreCase(Constants.TEST_T20)) {
			    logoPath = Constants.TEST_T20_BADGES;
			    base1Path = Constants.TEST_T20_BASE1;
			    base2Path = Constants.TEST_T20_BASE2;
			    text1Path = Constants.TEST_T20_TEXT1;
			    text2Path = Constants.TEST_T20_TEXT1;
			} else if (config.getBroadcaster().equalsIgnoreCase(Constants.TG20) || 
					config.getBroadcaster().equalsIgnoreCase(Constants.APLT20)) {
			    logoPath = Constants.TG20_LOGO;
			    base1Path = Constants.TG20_BASE1;
			    base2Path = Constants.TG20_BASE2;
			    text1Path = Constants.TG20_TEXT1;
			    text2Path = Constants.TG20_TEXT2;
			} else {
			    logoPath = Constants.MT20_LOGO;
			    base1Path = Constants.MT20_BASE1;
			    base2Path = Constants.MT20_BASE2;
			    text1Path = Constants.MT20_TEXT1;
			    text2Path = Constants.MT20_TEXT2;
			}
			
			switch (whatToProcess.split(",")[0]) {
			case "Shift_C":
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					
					if(inning.getBatting_team().getTeamBadge().equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2  + "SW" +"\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					}
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language"
							+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "SIX DISTANCE", "", 
							null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info02"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, whatToProcess.split(",")[2], "", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "METERS", "", null, 
							2, foreignLanguageDataList);
					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info01"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info03"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info04"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					break;
				default:
					//for others
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Badges*TEXTURE*IMAGE SET " 
							+ logoPath + inning.getBatting_team().getTeamBadge()+"\0", print_writers);
					break;
				}
				
				switch(config.getBroadcaster()) {
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "SIX DISTANCE", "", 
							null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$"
							+ "English$Info01*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, whatToProcess.split(",")[2], "", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "METERS", "", null, 
							2, foreignLanguageDataList);
					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$"
							+ "English$Info03*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$English$Info01*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$English$Info03*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$English$Info02*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$English$Info04*ACTIVE SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$Telugu$Info01*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$Telugu$Info03*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$Telugu$Info02*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$Telugu$Info04*ACTIVE SET 0\0", print_writers);
					break;
				}
				break;
			case "r":
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1  + team.getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2  + team.getTeamBadge() +"\0", print_writers);
					
					if(team.getTeamBadge().equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2  + "SW" +"\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1  + team.getTeamBadge() +"\0", print_writers);
					}
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language"
							+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_4, multilanguagedata, team.getTeamName1(), "", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "REVIEW", "", null, 2,foreignLanguageDataList);
					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info01"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, reviewData, "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info02"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info03"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info04"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$DRS_Bug$TopLine$Base$img_Base1*TEXTURE*IMAGE SET " + base1Path + team.getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$DRS_Bug$TopLine$Text$img_Text1*TEXTURE*IMAGE SET " + text1Path + team.getTeamBadge() +"\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$DRS_Bug$BottomLine$Base$img_Base2*TEXTURE*IMAGE SET " + base2Path + team.getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$DRS_Bug$BottomLine$Text$img_Text2*TEXTURE*IMAGE SET " + text2Path + team.getTeamBadge() +"\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$DRS_Bug$TopLine$Text$img_Text1$select_Language*FUNCTION*Omo*vis_con SET ", 
							config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_4, multilanguagedata, team.getTeamName1(), "", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "REVIEW", "", null, 2,foreignLanguageDataList);
					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$DRS_Bug$TopLine$Text$img_Text1$English$txt_TeamName*GEOM*TEXT SET ", 
							config, Constants.TG20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$DRS_Bug$BottomLine$Text$img_Text2$Side" + WhichSide + "$select_Language"
							+ "*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, reviewData, "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$DRS_Bug$BottomLine$Text$img_Text2$Side" + WhichSide + "$English$txt_Info"
							+ "*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					break;
				}
				break;
			
			case "Control_Shift_*":
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$gfx_Sponsor$TopLine$LogoAll$img_Logos*TEXTURE*IMAGE SET " 
						+ (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_SPONSOR : Constants.MT20_SPONSOR)  
						+ everestBug.getSponsor() +"\0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$gfx_Sponsor$select_Tagline*FUNCTION*Omo*vis_con SET 1\0", print_writers);
				
				if(everestBug.getText1().equalsIgnoreCase("1")) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$gfx_Sponsor$select_Tag*FUNCTION*Omo*vis_con SET 0\0", print_writers);
				}else if(everestBug.getText1().equalsIgnoreCase("2")) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$gfx_Sponsor$select_Tag*FUNCTION*Omo*vis_con SET 2\0", print_writers);
				}else {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$gfx_Sponsor$select_Tagline*FUNCTION*Omo*vis_con SET 0\0", print_writers);
				}
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$gfx_Sponsor$TaglineGrp$img_Text1$SingleLine$txt_Tagline*GEOM*TEXT SET " 
						+ everestBug.getText2()+"\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$gfx_Sponsor$TaglineGrp$img_Text1$DoubleLine$txt_Tagline*GEOM*TEXT SET " 
						+ everestBug.getText2()+"\0", print_writers);
				break;
			case "Control_Shift_F3": 
				String summary = "",team_name = "";
				
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					ForeignLanguageData target = null;
					String targetType = null;
					
					if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.SUPER_OVER) && matchAllData.getSetup().getMaxOvers() == 1) {
					    team_name = inning.getBatting_team().getTeamName1();
					    summary = "NEED " + CricketFunctions.GetTargetData(matchAllData).getTargetRuns() + " RUNS TO WIN FROM "
					            + (matchAllData.getSetup().getMaxOvers()*6) + " BALLS";
					    target = CricketFunctions.generateTargetAndEquationForeignLanguage(team_name, summary, "BALLS", null, multilanguagedata);
					} else {
					    if(matchAllData.getSetup().getTargetOvers() != null && matchAllData.getSetup().getTargetRuns() != 0) {
					        if(matchAllData.getSetup().getTargetOvers() != null && !matchAllData.getSetup().getTargetOvers().isEmpty()) {
					            team_name = inning.getBatting_team().getTeamName1();
					            targetType = (matchAllData.getSetup().getTargetType() != null && !matchAllData.getSetup().getTargetType().isEmpty())
					                    ? matchAllData.getSetup().getTargetType().toUpperCase() : null;
					            summary = "NEED " + CricketFunctions.GetTargetData(matchAllData).getTargetRuns() + " RUNS TO WIN FROM "
					                    + CricketFunctions.GetTargetData(matchAllData).getTargetOvers() + " OVERS"
					                    + (targetType != null ? " (" + targetType + ")" : "");
					            
					            target = CricketFunctions.generateTargetAndEquationForeignLanguage(team_name, summary, "OVERS", targetType, multilanguagedata);
					        }
					    } else {
					        team_name = inning.getBatting_team().getTeamName1();
					        summary = "NEED " + CricketFunctions.GetTargetData(matchAllData).getTargetRuns() + " RUNS TO WIN FROM "
					                + CricketFunctions.GetTargetData(matchAllData).getTargetOvers() + " OVERS";
					        target = CricketFunctions.generateTargetAndEquationForeignLanguage(team_name, summary, "OVERS", null, multilanguagedata);
					    }
					}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					
					if(inning.getBatting_team().getTeamBadge().equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2  + "SW" +"\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					}
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language"
							+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData.add(new ForeignLanguageData(target.getEnglishText(), target.getHindiText(), target.getTamilText(), target.getTeluguText()));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info01"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 1,foreignLanguageDataList);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info02"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info03"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info04"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					break;
				default:
					//for others 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Badges*TEXTURE*IMAGE SET " 
							+ logoPath  +inning.getBatting_team().getTeamBadge()+"\0", print_writers);
					break;
				}
				
				switch (config.getBroadcaster()) {
				case Constants.TRI_SERIES:  case Constants.MT20:
					if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.SUPER_OVER) && matchAllData.getSetup().getMaxOvers() == 1) {
						team_name = inning.getBatting_team().getTeamName1(); 
						summary = "NEED " + CricketFunctions.GetTargetData(matchAllData).getTargetRuns() + " RUNS TO WIN FROM " 
								+ (matchAllData.getSetup().getMaxOvers()*6) + " BALLS";
					}else {
						if(matchAllData.getSetup().getTargetOvers() != null && matchAllData.getSetup().getTargetRuns() != 0) {
							if(matchAllData.getSetup().getTargetOvers() != null && !matchAllData.getSetup().getTargetOvers().isEmpty()) {
								team_name = inning.getBatting_team().getTeamName1();
								summary = "NEED " + CricketFunctions.GetTargetData(matchAllData).getTargetRuns() + " RUNS TO WIN FROM " 
										+ CricketFunctions.GetTargetData(matchAllData).getTargetOvers() + " OVERS" + (matchAllData.getSetup().getTargetType() != null 
										&& !matchAllData.getSetup().getTargetType().isEmpty() ? " (" + matchAllData.getSetup().getTargetType().toUpperCase() +")":"");
							}
						}else {
							team_name = inning.getBatting_team().getTeamName1();
							summary = "NEED " + CricketFunctions.GetTargetData(matchAllData).getTargetRuns() + " RUNS TO WIN FROM " 
									+ CricketFunctions.GetTargetData(matchAllData).getTargetOvers() + " OVERS";
						}
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$BaseGrp$img_Text1*TEXTURE*IMAGE SET " 
							+ text1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info03*GEOM*TEXT SET " 
							+ team_name + " " + summary+"\0", print_writers);
					break;
				case Constants.TG20: case Constants.APLT20:
					ForeignLanguageData target = null;
					String targetType = null;
					
					if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.SUPER_OVER) && matchAllData.getSetup().getMaxOvers() == 1) {
					    team_name = inning.getBatting_team().getTeamName1();
					    summary = "NEED " + CricketFunctions.GetTargetData(matchAllData).getTargetRuns() + " RUNS TO WIN FROM "
					            + (matchAllData.getSetup().getMaxOvers()*6) + " BALLS";
					    target = CricketFunctions.generateTargetAndEquationForeignLanguage(team_name, summary, "BALLS", null, multilanguagedata);
					} else {
					    if(matchAllData.getSetup().getTargetOvers() != null && matchAllData.getSetup().getTargetRuns() != 0) {
					        if(matchAllData.getSetup().getTargetOvers() != null && !matchAllData.getSetup().getTargetOvers().isEmpty()) {
					            team_name = inning.getBatting_team().getTeamName1();
					            targetType = (matchAllData.getSetup().getTargetType() != null && !matchAllData.getSetup().getTargetType().isEmpty())
					                    ? matchAllData.getSetup().getTargetType().toUpperCase() : null;
					            summary = "NEED " + CricketFunctions.GetTargetData(matchAllData).getTargetRuns() + " RUNS TO WIN FROM "
					                    + CricketFunctions.GetTargetData(matchAllData).getTargetOvers() + " OVERS"
					                    + (targetType != null ? " (" + targetType + ")" : "");
					            
					            target = CricketFunctions.generateTargetAndEquationForeignLanguage(team_name, summary, "OVERS", targetType, multilanguagedata);
					        }
					    } else {
					        team_name = inning.getBatting_team().getTeamName1();
					        summary = "NEED " + CricketFunctions.GetTargetData(matchAllData).getTargetRuns() + " RUNS TO WIN FROM "
					                + CricketFunctions.GetTargetData(matchAllData).getTargetOvers() + " OVERS";
					        target = CricketFunctions.generateTargetAndEquationForeignLanguage(team_name, summary, "OVERS", null, multilanguagedata);
					    }
					}
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData.add(new ForeignLanguageData(target.getEnglishText(), target.getHindiText(), target.getTamilText(), target.getTeluguText()));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$"
							+ "English$Info03*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$English$Info01*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$English$Info03*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$English$Info02*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$English$Info04*ACTIVE SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$Telugu$Info01*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$Telugu$Info03*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$Telugu$Info02*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$Telugu$Info04*ACTIVE SET 0\0", print_writers);
					break;
				}
				break;
			case "Control_Shift_R":
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					String matchResult="", hindiMatchResult = "", whichLogo="";
					matchResult = CricketFunctions.GenerateMatchSummaryStatus(inning.getInningNumber(), matchAllData, CricketUtil.FULL, "", 
							config.getBroadcaster(), false).getTargetOrResult().toUpperCase();
					hindiMatchResult = CricketFunctions.GenerateMatchSummaryStatusForeignLanguage(inning.getInningNumber(), matchAllData, CricketUtil.FULL, "", 
							config.getBroadcaster(), false, multilanguagedata, false).getHindiText().toUpperCase();
					
					if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.SUPER_OVER)) {
						whichLogo = "EVENT";
					}else {
						if(matchResult.contains(matchAllData.getSetup().getHomeTeam().getTeamName1())) {
							whichLogo = matchAllData.getSetup().getHomeTeam().getTeamBadge();
						}else {
							whichLogo = matchAllData.getSetup().getAwayTeam().getTeamBadge();
						}
					}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1  + whichLogo +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2  + whichLogo +"\0", print_writers);
					
					if(whichLogo.equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2  + "SW" +"\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1  + whichLogo +"\0", print_writers);
					}
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language"
							+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData.add(new ForeignLanguageData(matchResult, hindiMatchResult, "", ""));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info01"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info02"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info03"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info04"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					break;
				default:
					//for others
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info01*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info03*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info02*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info04*ACTIVE SET 0\0", print_writers);
					break;
				}
				
				String matchResult="", teluguMatchResult = "", whichLogo="";
				matchResult = CricketFunctions.GenerateMatchSummaryStatus(inning.getInningNumber(), matchAllData, CricketUtil.FULL, "", 
						config.getBroadcaster(), false).getTargetOrResult().toUpperCase();
				teluguMatchResult = CricketFunctions.GenerateMatchSummaryStatusForeignLanguage(inning.getInningNumber(), matchAllData, CricketUtil.FULL, "", 
						config.getBroadcaster(), false, multilanguagedata, false).getTeluguText().toUpperCase();
				
				switch(config.getBroadcaster()) {
				case Constants.TG20: case Constants.APLT20:
					if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.SUPER_OVER)) {
						whichLogo = "EVENT";
					}else {
						if(matchResult.contains(matchAllData.getSetup().getHomeTeam().getTeamName1())) {
							whichLogo = matchAllData.getSetup().getHomeTeam().getTeamBadge();
						}else {
							whichLogo = matchAllData.getSetup().getAwayTeam().getTeamBadge();
						}
					}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Base1*TEXTURE*IMAGE SET " + base1Path + whichLogo +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Base2*TEXTURE*IMAGE SET " + base2Path + whichLogo +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Badges*TEXTURE*IMAGE SET " + logoPath + whichLogo +"\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData.add(new ForeignLanguageData(matchResult, "", "", teluguMatchResult));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$"
							+ "English$Info03*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$English$Info01*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$English$Info03*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$English$Info02*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$English$Info04*ACTIVE SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$Telugu$Info01*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$Telugu$Info03*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$Telugu$Info02*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$Telugu$Info04*ACTIVE SET 0\0", print_writers);
					break;
				default:
					if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.SUPER_OVER)) {
						if(matchResult.contains("tied")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide 
									+ "$Single$img_Badges*TEXTURE*IMAGE SET "+(config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_LOGO : Constants.MT20_LOGO) +"EVENT"+"\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single" + 
									"$img_Base1*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_BASE1 : Constants.MT20_BASE1)  + "EVENT" +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single" + 
									"$img_Base2*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_BASE2 : Constants.MT20_BASE2)  + "EVENT" +"\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$BaseGrp" + 
									"$img_Text1*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_TEXT1 : Constants.MT20_TEXT1)  + "EVENT" +"\0", print_writers);
							
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide 
									+ "$Single$Info03*GEOM*TEXT SET SUPER OVER TIED, WINNER WILL BE DECIDED BY ANOTHER SUPER OVER\0", print_writers);
						}else {
							if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.SUPER_OVER)) {
								if(CricketFunctions.GetTargetData(matchAllData).getRemaningRuns() <= 0) {
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single" + 
											"$img_Base1*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_BASE1 : Constants.MT20_BASE1)  + 
											matchAllData.getMatch().getInning().get(1).getBatting_team().getTeamBadge() +"\0", print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single" + 
											"$img_Base2*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_BASE2 : Constants.MT20_BASE2)  + 
											matchAllData.getMatch().getInning().get(1).getBatting_team().getTeamBadge() +"\0", print_writers);
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$BaseGrp" + 
											"$img_Text1*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_TEXT1 : Constants.MT20_TEXT1)  + 
											matchAllData.getMatch().getInning().get(1).getBatting_team().getTeamBadge() +"\0", print_writers);
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Badges*TEXTURE*IMAGE SET "
											+ (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_LOGO : Constants.MT20_LOGO) +matchAllData.getMatch().getInning().get(1).getBatting_team().getTeamBadge()+"\0", print_writers);
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info03*GEOM*TEXT SET "
											+ (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? matchAllData.getMatch().getInning().get(1).getBatting_team().getTeamName3() 
											: matchAllData.getMatch().getInning().get(1).getBatting_team().getTeamName1()) + " WIN THE SUPER OVER\0", print_writers);
								}else if(matchAllData.getMatch().getInning().get(1).getTotalWickets() >= 10 || 
										matchAllData.getMatch().getInning().get(1).getTotalOvers() >= matchAllData.getSetup().getMaxOvers()) {
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single" + 
											"$img_Base1*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_BASE1 : Constants.MT20_BASE1)  + 
											matchAllData.getMatch().getInning().get(1).getBowling_team().getTeamBadge() +"\0", print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single" + 
											"$img_Base2*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_BASE2 : Constants.MT20_BASE2)  + 
											matchAllData.getMatch().getInning().get(1).getBowling_team().getTeamBadge() +"\0", print_writers);
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$BaseGrp" + 
											"$img_Text1*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_TEXT1 : Constants.MT20_TEXT1)  + 
											matchAllData.getMatch().getInning().get(1).getBowling_team().getTeamBadge() +"\0", print_writers);
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Badges*TEXTURE*IMAGE SET "
											+ (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_LOGO : Constants.MT20_LOGO) +matchAllData.getMatch().getInning().get(1).getBowling_team().getTeamBadge()+"\0", print_writers);
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info03*GEOM*TEXT SET " + 
											(config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? matchAllData.getMatch().getInning().get(1).getBatting_team().getTeamName3() 
													: matchAllData.getMatch().getInning().get(1).getBatting_team().getTeamName1()) + " WIN THE SUPER OVER\0", print_writers);
								}
							}else {
								for(Team tm : cricketService.getTeams()) {
									if(matchResult.contains(tm.getTeamName1())) {
										
										CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single" + 
												"$img_Base1*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_BASE1 : Constants.MT20_BASE1)  + 
												tm.getTeamBadge() +"\0", print_writers);
										CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single" + 
												"$img_Base2*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_BASE2 : Constants.MT20_BASE2)  + 
												tm.getTeamBadge() +"\0", print_writers);
										
										CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$BaseGrp" + 
												"$img_Text1*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_TEXT1 : Constants.MT20_TEXT1)  + 
												tm.getTeamBadge() +"\0", print_writers);
										
										CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Badges"
												+ "*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_LOGO : Constants.MT20_LOGO) +tm.getTeamBadge()+"\0", print_writers);
									}
								}
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info03*GEOM*TEXT SET " + 
										matchResult.split("WIN")[0] + " WIN " + matchResult.split("WIN")[1] + "\0", print_writers);
							}
						}
					}else {
						if(matchResult.contains("tied")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single" + 
									"$img_Base1*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_BASE1 : Constants.MT20_BASE1)  + "EVENT" +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single" + 
									"$img_Base2*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_BASE2 : Constants.MT20_BASE2)  + "EVENT" +"\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$BaseGrp" + 
									"$img_Text1*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_TEXT1 : Constants.MT20_TEXT1)  + "EVENT" +"\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide 
									+ "$Single$img_Badges*TEXTURE*IMAGE SET "+(config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_LOGO : Constants.MT20_LOGO) +"EVENT"+"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide 
									+ "$Single$Info03*GEOM*TEXT SET MATCH TIED, WINNER WILL BE DECIDED BY SUPER OVER\0", print_writers);
						}else {
							for(Team tm : cricketService.getTeams()) {
								if(matchResult.contains(tm.getTeamName1())) {
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single" + 
											"$img_Base1*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_BASE1 : Constants.MT20_BASE1)  + 
											tm.getTeamBadge() +"\0", print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single" + 
											"$img_Base2*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_BASE2 : Constants.MT20_BASE2)  + 
											tm.getTeamBadge() +"\0", print_writers);
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$BaseGrp" + 
											"$img_Text1*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_TEXT1 : Constants.MT20_TEXT1)  + 
											tm.getTeamBadge() +"\0", print_writers);
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Badges"
											+ "*TEXTURE*IMAGE SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? Constants.TRI_SERIES_LOGO : Constants.MT20_LOGO) +tm.getTeamBadge()+"\0", print_writers);
								}
							}
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info03*GEOM*TEXT SET " 
									+ matchResult.split("WIN")[0] + " WIN " + matchResult.split("WIN")[1] + "\0", print_writers);
						}
					}
					break;
				}
				break;
			case "Control_Shift_J":
				
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1  + (performanceBug.getSponsor() != null ? performanceBug.getSponsor() : "EVENT") +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2  + (performanceBug.getSponsor() != null ? performanceBug.getSponsor() : "EVENT") +"\0", print_writers);
					
					if((performanceBug.getSponsor() != null ? performanceBug.getSponsor() : "EVENT").equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2  + "SW" +"\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1  + (performanceBug.getSponsor() != null ? performanceBug.getSponsor() : "EVENT") +"\0", print_writers);
					}
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language"
							+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, performanceBug.getPlayerName(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info01"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, performanceBug.getSubheader(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info02"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "", String.valueOf(performanceBug.getScore()), null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info03"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "", performanceBug.getText4(), null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info04"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					break;
				default:
					//for others
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 4\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SelectInfo*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SponsorLogo$select_Sponsor"
							+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					break;
				}
				
				switch (config.getBroadcaster()) {
				case Constants.TRI_SERIES:  case Constants.MT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$img_Badges*TEXTURE*IMAGE SET " 
							+ logoPath + (performanceBug.getSponsor() != null ? performanceBug.getSponsor() : "EVENT") + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Logo$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path + (performanceBug.getSponsor() != null ? performanceBug.getSponsor() : "EVENT") +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Logo$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path + (performanceBug.getSponsor() != null ? performanceBug.getSponsor() : "EVENT") +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$BaseGrp$img_Text1*TEXTURE*IMAGE SET " 
							+ text1Path + (performanceBug.getSponsor() != null ? performanceBug.getSponsor() : "EVENT") +"\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info01" 
							+ "*GEOM*TEXT SET " + performanceBug.getPlayerName() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info03" 
							+ "*GEOM*TEXT SET " + performanceBug.getScore() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info04" 
							+ "*GEOM*TEXT SET  " + performanceBug.getText4() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info02" 
							+ "*GEOM*TEXT SET " + performanceBug.getSubheader() + "\0", print_writers);
					break;
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$img_Badges*TEXTURE*IMAGE SET " 
							+ logoPath + (performanceBug.getSponsor() != null ? performanceBug.getSponsor() : "EVENT") + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Logo$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path + (performanceBug.getSponsor() != null ? performanceBug.getSponsor() : "EVENT") +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Logo$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path + (performanceBug.getSponsor() != null ? performanceBug.getSponsor() : "EVENT") +"\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info03" 
							+ "*GEOM*TEXT SET " + performanceBug.getScore() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info04" 
							+ "*GEOM*TEXT SET  " + performanceBug.getText4() + "\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, performanceBug.getPlayerName(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "English$Info01*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, performanceBug.getSubheader(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "English$Info02*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					break;
				}
				break;
			case "Control_y":
				
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					
					if(inning.getBatting_team().getTeamBadge().equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2  + "SW" +"\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					}
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language"
							+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "POWERPLAY", 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info01"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.FULLNAME, multilanguagedata, 
							inning.getBatting_team().getTeamName1(), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info02"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info03*GEOM*TEXT SET " 
							+ CricketFunctions.getPowerPlayScore(inning, inning.getInningNumber(), "-", matchAllData) + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$Hindi$Info03*GEOM*TEXT SET " 
							+ CricketFunctions.getPowerPlayScore(inning, inning.getInningNumber(), "-", matchAllData) + "\0", print_writers);
					
//					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
//					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info03"
//							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info04"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					break;
				default:
					//for others
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 4\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SelectInfo*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SponsorLogo$select_Sponsor"
							+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$img_Badges*TEXTURE*IMAGE SET "
							+ logoPath + inning.getBatting_team().getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Logo$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Logo$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					break;
				}
				
				switch (config.getBroadcaster()) {
				case Constants.TRI_SERIES:  case Constants.MT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$BaseGrp" + 
							"$img_Text1*TEXTURE*IMAGE SET " + text1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					break;
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info03*GEOM*TEXT SET " 
							+ CricketFunctions.getPowerPlayScore(inning, inning.getInningNumber(), "-", matchAllData) + "\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "POWERPLAY", 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "English$Info01*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_4, multilanguagedata, 
							inning.getBatting_team().getTeamName1(), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "English$Info02*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info01" 
							+ "*GEOM*TEXT SET POWERPLAY\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info02" 
							+ "*GEOM*TEXT SET " + inning.getBatting_team().getTeamName1()+ "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info03*GEOM*TEXT SET " 
							+ CricketFunctions.getPowerPlayScore(inning, inning.getInningNumber(), "-", matchAllData) + "\0", print_writers);
					break;
				}
				break;
			case "5":
				switch (config.getBroadcaster()) {
				case Constants.ILT20:
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$Header$img_Text3$select_Language*FUNCTION*Omo*vis_con SET ", 
							config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "THIS MATCH FOURS", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$Header$img_Text3$English$txt_Header*GEOM*TEXT SET ", 
							config, Constants.TG20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$Thousands*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$Thousands*ACTIVE SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$Hundreds*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$Hundreds*ACTIVE SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$txt_Hundread*GEOM*TEXT SET "
							+ this_data_str.get(0).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$txt_Thousands*GEOM*TEXT SET "
							+ this_data_str.get(0).split(",")[0] + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$txt_Thousands*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[0] + "\0", print_writers);
					break;
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Text2$select_Language*FUNCTION*Omo*vis_con SET ", 
							config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "THIS MATCH FOURS", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Text2$English$txt_Header*GEOM*TEXT SET ", 
							config, Constants.TG20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$Tournament_Sixes$band$select_Sponsor*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Thousands*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[0] + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Thousands*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[0] + "\0", print_writers);
					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Base2*TEXTURE*IMAGE SET " + base2Path  + "EVENT" +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Text2*TEXTURE*IMAGE SET " + text2Path  + "EVENT" +"\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Badge$img_Base01*TEXTURE*IMAGE SET " + base1Path  + "EVENT" +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Badge$img_Base02*TEXTURE*IMAGE SET " + base2Path  + "EVENT" +"\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$img_Text1*TEXTURE*IMAGE SET " + text1Path  + "EVENT" +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$base$img_base1*TEXTURE*IMAGE SET " + base1Path  + "EVENT" +"\0", print_writers);

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Base2*TEXTURE*IMAGE SET "
							+ "IMAGE*/Default/Essentials/Textures/Color01\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$txt_Header*GEOM*TEXT SET THIS MATCH FOURS\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$Tournament_Sixes$Sponsor$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[0] + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[0] + "\0", print_writers);
					break;
				}
				
				break;	
			case ";":
				switch (config.getBroadcaster()) {
				case Constants.ILT20:
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$Header$img_Text3$select_Language*FUNCTION*Omo*vis_con SET ", 
							config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "THIS MATCH SIXES", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$Header$img_Text3$English$txt_Header*GEOM*TEXT SET ", 
							config, Constants.TG20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$Thousands*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$Thousands*ACTIVE SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$Hundreds*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$Hundreds*ACTIVE SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$txt_Hundread*GEOM*TEXT SET "
							+ this_data_str.get(0).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$txt_Thousands*GEOM*TEXT SET "
							+ this_data_str.get(0).split(",")[0] + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$txt_Thousands*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[0] + "\0", print_writers);
					break;
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Text2$select_Language*FUNCTION*Omo*vis_con SET ", 
							config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "THIS MATCH SIXES", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Text2$English$txt_Header*GEOM*TEXT SET ", 
							config, Constants.TG20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$Tournament_Sixes$band$select_Sponsor*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Thousands*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[0] + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Thousands*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[0] + "\0", print_writers);
					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Base2*TEXTURE*IMAGE SET " + base2Path  + "EVENT" +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Text2*TEXTURE*IMAGE SET " + text2Path  + "EVENT" +"\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Badge$img_Base01*TEXTURE*IMAGE SET " + base1Path  + "EVENT" +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Badge$img_Base02*TEXTURE*IMAGE SET " + base2Path  + "EVENT" +"\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$img_Text1*TEXTURE*IMAGE SET " + text1Path  + "EVENT" +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$base$img_base1*TEXTURE*IMAGE SET " + base1Path  + "EVENT" +"\0", print_writers);

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Base2*TEXTURE*IMAGE SET "
							+ "IMAGE*/Default/Essentials/Textures/Color01\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$txt_Header*GEOM*TEXT SET THIS MATCH SIXES\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$Tournament_Sixes$Sponsor$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[0] + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[0] + "\0", print_writers);
					break;
				}
				
				break;
			case "Control_4":
				
				switch (config.getBroadcaster()) {
				case Constants.ILT20:
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$Header$img_Text3$select_Language*FUNCTION*Omo*vis_con SET ", 
							config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "TOURNAMENT FOURS", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$Header$img_Text3$English$txt_Header*GEOM*TEXT SET ", 
							config, Constants.TG20, print_writers, foreignLanguageData);
					
					if(Integer.valueOf(this_data_str.get(0).split(",")[0]) <= 0 && Integer.valueOf(this_data_str.get(1).split(",")[0]) <= 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$Thousands*ACTIVE SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$Thousands*ACTIVE SET 0\0", print_writers);
					}else if(Integer.valueOf(this_data_str.get(0).split(",")[0]) <= 0 && Integer.valueOf(this_data_str.get(1).split(",")[0]) > 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$Thousands*ACTIVE SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$Thousands*ACTIVE SET 1\0", print_writers);
					}else if(Integer.valueOf(this_data_str.get(0).split(",")[0]) > 0 && Integer.valueOf(this_data_str.get(1).split(",")[0]) > 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$Thousands*ACTIVE SET 1\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$Thousands*ACTIVE SET 1\0", print_writers);
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$Hundreds*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$Hundreds*ACTIVE SET 1\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$txt_Hundread*GEOM*TEXT SET "
							+ this_data_str.get(0).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$txt_Thousands*GEOM*TEXT SET "
							+ this_data_str.get(0).split(",")[0] + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$txt_Thousands*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[0] + "\0", print_writers);
					break;
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					switch (config.getBroadcaster()) {
					case Constants.TG20:
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Text2$select_Language*FUNCTION*Omo*vis_con SET ", 
								config, Constants.TG20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "TOURNAMENT FOURS", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Text2$English$txt_Header*GEOM*TEXT SET ", 
								config, Constants.TG20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$Tournament_Sixes$band$select_Sponsor*FUNCTION*Omo*vis_con SET 1\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$Sponsor$Base*TEXTURE*IMAGE SET "
								+ Constants.TG20_SPONSOR + "SREENIDHI" + "\0", print_writers);
						break;
					case Constants.APLT20:
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Text1$select_Language*FUNCTION*Omo*vis_con SET ", 
								config, Constants.TG20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "TOURNAMENT FOURS", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Text1$English$txt_Header*GEOM*TEXT SET ", 
								config, Constants.TG20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$Tournament_Sixes$band$select_Sponsor*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						break;
					}
					
					if(Integer.valueOf(this_data_str.get(0).split(",")[0]) <= 0 && Integer.valueOf(this_data_str.get(1).split(",")[0]) <= 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Thousands*ACTIVE SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Thousands*ACTIVE SET 0\0", print_writers);
					}else if(Integer.valueOf(this_data_str.get(0).split(",")[0]) <= 0 && Integer.valueOf(this_data_str.get(1).split(",")[0]) > 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Thousands*ACTIVE SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Thousands*ACTIVE SET 1\0", print_writers);
					}else if(Integer.valueOf(this_data_str.get(0).split(",")[0]) > 0 && Integer.valueOf(this_data_str.get(1).split(",")[0]) > 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Thousands*ACTIVE SET 1\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Thousands*ACTIVE SET 1\0", print_writers);
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Hundread*GEOM*TEXT SET "
							+ this_data_str.get(0).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Thousands*GEOM*TEXT SET "
							+ this_data_str.get(0).split(",")[0] + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Thousands*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[0] + "\0", print_writers);
					break;
				default:
					switch (config.getBroadcaster()) {
					case Constants.TEST_T20:
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Base2*TEXTURE*IMAGE SET " + base2Path  + "EVENT" +"\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Text2*TEXTURE*IMAGE SET " + text2Path  + "EVENT" +"\0", print_writers);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Badge$img_Base01*TEXTURE*IMAGE SET " + base1Path  + "EVENT" +"\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Badge$img_Base02*TEXTURE*IMAGE SET " + base2Path  + "EVENT" +"\0", print_writers);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$img_Text1*TEXTURE*IMAGE SET " + text1Path  + "EVENT" +"\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$base$img_base1*TEXTURE*IMAGE SET " + base1Path  + "EVENT" +"\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Base2*TEXTURE*IMAGE SET "
								+ "IMAGE*/Default/Essentials/Textures/Color01\0", print_writers);
						break;
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$txt_Header*GEOM*TEXT SET TOURNAMENT FOURS\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$Tournament_Sixes$Sponsor$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Hundread*GEOM*TEXT SET "
							+ this_data_str.get(0).split(",")[1] + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[1] + "\0", print_writers);
					break;
				}
				
				break;	
			case "6":
				switch (config.getBroadcaster()) {
				case Constants.ILT20:
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$Header$img_Text3$select_Language*FUNCTION*Omo*vis_con SET ", 
							config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "TOURNAMENT SIXES", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$Header$img_Text3$English$txt_Header*GEOM*TEXT SET ", 
							config, Constants.TG20, print_writers, foreignLanguageData);
					
					if(Integer.valueOf(this_data_str.get(0).split(",")[0]) <= 0 && Integer.valueOf(this_data_str.get(1).split(",")[0]) <= 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$Thousands*ACTIVE SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$Thousands*ACTIVE SET 0\0", print_writers);
					}else if(Integer.valueOf(this_data_str.get(0).split(",")[0]) <= 0 && Integer.valueOf(this_data_str.get(1).split(",")[0]) > 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$Thousands*ACTIVE SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$Thousands*ACTIVE SET 1\0", print_writers);
					}else if(Integer.valueOf(this_data_str.get(0).split(",")[0]) > 0 && Integer.valueOf(this_data_str.get(1).split(",")[0]) > 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$Thousands*ACTIVE SET 1\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$Thousands*ACTIVE SET 1\0", print_writers);
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$Hundreds*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$Hundreds*ACTIVE SET 1\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$txt_Hundread*GEOM*TEXT SET "
							+ this_data_str.get(0).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_1$txt_Thousands*GEOM*TEXT SET "
							+ this_data_str.get(0).split(",")[0] + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Counter$MiniOut$DataAll$Side_2$txt_Thousands*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[0] + "\0", print_writers);
					break;
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					switch (config.getBroadcaster()) {
					case Constants.TG20:
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Text2$select_Language*FUNCTION*Omo*vis_con SET ", 
								config, Constants.TG20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "TOURNAMENT SIXES", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Text2$English$txt_Header*GEOM*TEXT SET ", 
								config, Constants.TG20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$Tournament_Sixes$band$select_Sponsor*FUNCTION*Omo*vis_con SET 1\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$Sponsor$Base*TEXTURE*IMAGE SET "
								+ Constants.TG20_SPONSOR + "GMR_MAIN" + "\0", print_writers);
						break;
					case Constants.APLT20:
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Text1$select_Language*FUNCTION*Omo*vis_con SET ", 
								config, Constants.TG20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "TOURNAMENT SIXES", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Text1$English$txt_Header*GEOM*TEXT SET ", 
								config, Constants.TG20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$Tournament_Sixes$band$select_Sponsor*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						break;
					}
					
					if(Integer.valueOf(this_data_str.get(0).split(",")[0]) <= 0 && Integer.valueOf(this_data_str.get(1).split(",")[0]) <= 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Thousands*ACTIVE SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Thousands*ACTIVE SET 0\0", print_writers);
					}else if(Integer.valueOf(this_data_str.get(0).split(",")[0]) <= 0 && Integer.valueOf(this_data_str.get(1).split(",")[0]) > 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Thousands*ACTIVE SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Thousands*ACTIVE SET 1\0", print_writers);
					}else if(Integer.valueOf(this_data_str.get(0).split(",")[0]) > 0 && Integer.valueOf(this_data_str.get(1).split(",")[0]) > 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Thousands*ACTIVE SET 1\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Thousands*ACTIVE SET 1\0", print_writers);
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Thousands*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[0] + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[1] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Thousands*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[0] + "\0", print_writers);
					break;
				default:
					switch (config.getBroadcaster()) {
					case Constants.TEST_T20:
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Base2*TEXTURE*IMAGE SET " + base2Path  + "EVENT" +"\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Text2*TEXTURE*IMAGE SET " + text2Path  + "EVENT" +"\0", print_writers);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Badge$img_Base01*TEXTURE*IMAGE SET " + base1Path  + "EVENT" +"\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Badge$img_Base02*TEXTURE*IMAGE SET " + base2Path  + "EVENT" +"\0", print_writers);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$img_Text1*TEXTURE*IMAGE SET " + text1Path  + "EVENT" +"\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$base$img_base1*TEXTURE*IMAGE SET " + base1Path  + "EVENT" +"\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$band$img_Base2*TEXTURE*IMAGE SET "
								+ "IMAGE*/Default/Essentials/Textures/Color01\0", print_writers);
						break;
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$txt_Header*GEOM*TEXT SET TOURNAMENT SIXES\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$Tournament_Sixes$Sponsor$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_1$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(0).split(",")[1] + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Unit*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[3] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Ten*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[2] + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Tournament_Sixes$Data$Side_2$txt_Hundread*GEOM*TEXT SET " 
							+ this_data_str.get(1).split(",")[1] + "\0", print_writers);
					break;
				}
				
				break;
			case "Shift_I":
				switch (config.getBroadcaster()) {
				case Constants.ILT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$HeaderBase$img_Base3*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE3 + team.getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$HeaderBase$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2 + team.getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$Header$Side1$img_Text3*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_TEXT3 + team.getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$Header$Side2$img_Text3*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_TEXT3 + team.getTeamBadge() + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$DataAll$DataBaseIn$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1 + team.getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$DataAll$DataBaseIn$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2 + team.getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$DataAll$DataBaseIn$img_Base3*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE3 + team.getTeamBadge() + "\0", print_writers);
					
					//IN
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$MainPositionY$Header$Header_In$Side1$"
							+ "Name_flag_Out$Name_flag_In$img_Text3$Maxsize$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, "", multilanguagedata, inPlayer.getFull_name(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$MainPositionY$Header$Header_In$Side1$"
							+ "Name_flag_Out$Name_flag_In$img_Text3$Maxsize$English$txt_Header*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$Header$Side1$MaxSize$"
							+ "English$txt_Header*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$Header$Side1$Flag$img_Flag"
							+ "*TEXTURE*IMAGE SET " + Constants.ILT20_FLAG + inPlayer.getNationality() + " \0", print_writers);
					
					if(config.getPrimaryIpAddress().equalsIgnoreCase(Constants.LOCALHOST)) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$DataAll$Data$Side_1$img_Player*TEXTURE*IMAGE SET "
								+ Constants.ILT20_LOCAL_PHOTO_PATH + Constants.BLANK + CricketUtil.PNG_EXTENSION + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$DataAll$Data$Side_1$img_Player*TEXTURE*IMAGE SET "
								+ Constants.ILT20_LOCAL_PHOTO_PATH + "\\\\" + team.getTeamName4() + "\\\\" + "SMALL" + "\\\\" + inPlayer.getPhoto() 
								+ CricketUtil.PNG_EXTENSION + "\0", print_writers);
						
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$DataAll$Data$Side_1$img_Player*TEXTURE*IMAGE SET "
								+ "\\\\" + config.getPrimaryIpAddress() + "\\" + Constants.ILT20_PHOTO_PATH + "\\\\" + Constants.BLANK + CricketUtil.PNG_EXTENSION + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$DataAll$Data$Side_1$img_Player*TEXTURE*IMAGE SET "
								+ "\\\\" + config.getPrimaryIpAddress() + "\\" + Constants.ILT20_PHOTO_PATH + "\\\\" + team.getTeamName4() + "\\\\" + "SMALL" + "\\\\" 
								+ inPlayer.getPhoto() + CricketUtil.PNG_EXTENSION + "\0", print_writers);
					}
					
					//OUT
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$MainPositionY$Header$Header_In$Side2$"
							+ "Name_flag_Out$Name_flag_In$img_Text3$Maxsize$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, "", multilanguagedata, outPlayer.getFull_name(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$MainPositionY$Header$Header_In$Side2$"
							+ "Name_flag_Out$Name_flag_In$img_Text3$Maxsize$English$txt_Header*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$Header$Side2$Flag$img_Flag*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_FLAG + outPlayer.getNationality() + " \0", print_writers);
					
					if(config.getPrimaryIpAddress().equalsIgnoreCase(Constants.LOCALHOST)) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$DataAll$Data$Side_2$img_Player*TEXTURE*IMAGE SET "
								+ Constants.ILT20_LOCAL_PHOTO_PATH + Constants.BLANK + CricketUtil.PNG_EXTENSION + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$DataAll$Data$Side_2$img_Player*TEXTURE*IMAGE SET "
								+ Constants.ILT20_LOCAL_PHOTO_PATH + "\\\\" + team.getTeamName4() + "\\\\" + "SMALL" + "\\\\" + outPlayer.getPhoto() 
								+ CricketUtil.PNG_EXTENSION + "\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$DataAll$Data$Side_2$img_Player*TEXTURE*IMAGE SET "
								+ "\\\\" + config.getPrimaryIpAddress() + "\\\\" + Constants.ILT20_PHOTO_PATH + "\\\\" + Constants.BLANK + CricketUtil.PNG_EXTENSION + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POPUp_Impact_Sub$MiniOut$DataAll$Data$Side_2$img_Player*TEXTURE*IMAGE SET "
								+ "\\\\" + config.getPrimaryIpAddress() + "\\\\" + Constants.ILT20_PHOTO_PATH + "\\\\" + team.getTeamName4() + "\\\\" + "SMALL" + "\\\\" 
								+ outPlayer.getPhoto() + CricketUtil.PNG_EXTENSION + "\0", print_writers);
					}
					
					break;
				}
				break;
			case "Control_Shift_U": 
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$Header$select_Language*FUNCTION*Omo*vis_con SET ", 
							config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, battingCard.getPlayer().getTicker_name(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$Header$English$txt_Header*GEOM*TEXT SET ", 
							config, Constants.ILT20, print_writers, foreignLanguageData);
					
					if(inning.getBatting_team().getTeamBadge().equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$img_Text1*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2 + "SW" + "\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$img_Text1*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1 + inning.getBatting_team().getTeamBadge() + "\0", print_writers);
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1 + inning.getBatting_team().getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2 + inning.getBatting_team().getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Base$img_Base3*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE3 + inning.getBatting_team().getTeamBadge() + "\0", print_writers);
					
//					switch (whatToProcess.split(",")[4].toUpperCase()) {
//					case "WITHOUT":
//						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$POP_UP$band$select_Sponsor"
//								+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
//						break;
//					case "WITH":
//						switch (whatToProcess.split(",")[3].toUpperCase()) {
//						case "STRIKERATE":
//							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$POP_UP$band$select_Sponsor"
//									+ "*FUNCTION*Omo*vis_con SET 1\0", print_writers);
//							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Sponsor$Base*TEXTURE*IMAGE SET "
//									+ Constants.TG20_SPONSOR + "CREADAI_MAIN" + "\0", print_writers);
//							break;
//						default:
//							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$POP_UP$band$select_Sponsor"
//									+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
//							break;
//						}
//						break;
//					}
					
					switch (whatToProcess.split(",")[3].toUpperCase()) {
					case "SCORE":
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "THIS MATCH", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$English$txt_Header"
									+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
								+ battingCard.getRuns() + (battingCard.getStatus().equalsIgnoreCase(CricketUtil.NOT_OUT)?"*":"") + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " 
								+ battingCard.getBalls() + "\0", print_writers);
						break;
						
					case "STRIKERATE":
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "STRIKE RATE", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$English$txt_Header"
									+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + 
								"$Score*GEOM*TEXT SET \0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide 
								+ "$Balls*GEOM*TEXT SET " + CricketFunctions.generateStrikeRate(battingCard.getRuns(), battingCard.getBalls(), 1) + "\0", print_writers);
						
						break;
					
					case "BOUNDARY":
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "FOURS", "", null, 1,foreignLanguageDataList);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "/", "", null, 2,foreignLanguageDataList);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "SIXES", "", null, 3,foreignLanguageDataList);
							
							foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$English$txt_Header"
									+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + 
									"$Score*GEOM*TEXT SET \0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide 
									+ "$Balls*GEOM*TEXT SET " + battingCard.getFours() + "/" + battingCard.getSixes() + "\0", print_writers);
						
						break;
					case "BOUNDARY_PERCENT":
					    int fours = battingCard.getFours();
					    int sixes = battingCard.getSixes();
					    int totalRuns = battingCard.getRuns();
					    int boundaryRuns = (fours * 4) + (sixes * 6);
					    double boundaryPercent = 0;
					    if (totalRuns > 0) {
					        boundaryPercent = (boundaryRuns * 100.0) / totalRuns;
					    }
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "BOUNDARY", "", null, 1,foreignLanguageDataList);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "%", "", null, 2,foreignLanguageDataList);
							
							foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$English$txt_Header"
									+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
				
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + 
									"$Score*GEOM*TEXT SET \0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide 
									+ "$Balls*GEOM*TEXT SET " + String.format("%.0f", boundaryPercent) + "\0", print_writers);
					    break;
					}
					break;
				default:
					switch (config.getBroadcaster()) {
					case Constants.TG20: case Constants.APLT20:
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Text$select_Language*FUNCTION*Omo*vis_con SET ", 
								config, Constants.TG20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, battingCard.getPlayer().getTicker_name(), 
								"", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Text$English$txt_Header*GEOM*TEXT SET ", 
								config, Constants.TG20, print_writers, foreignLanguageData);
						
						switch (whatToProcess.split(",")[4].toUpperCase()) {
						case "WITHOUT":
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$POP_UP$band$select_Sponsor"
									+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
							break;
						case "WITH":
							switch (whatToProcess.split(",")[3].toUpperCase()) {
							case "STRIKERATE":
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$POP_UP$band$select_Sponsor"
										+ "*FUNCTION*Omo*vis_con SET 1\0", print_writers);
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Sponsor$Base*TEXTURE*IMAGE SET "
										+ Constants.TG20_SPONSOR + "CREADAI_MAIN" + "\0", print_writers);
								break;
							default:
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$POP_UP$band$select_Sponsor"
										+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
								break;
							}
							break;
						}
						break;
					default:
						switch (config.getBroadcaster()) {
						case Constants.TEST_T20:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$img_RightBase*TEXTURE*IMAGE SET " + Constants.TEST_T20_RIGHTBASE + 
									IndexController.whichBase +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$img_Base1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1  + 
									(IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") +"\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$img_base1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 
									+ IndexController.whichBase +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$img_base2*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE2 
									+ IndexController.whichBase +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$img_base1_Mask*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 
									+ IndexController.whichBase +"\0", print_writers);
							
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 
									+ (IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$ScoreGrp$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 
									+ (IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") +"\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Base1*TEXTURE*IMAGE SET " + base1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
							
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Base*TEXTURE*IMAGE SET " + base1Path + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Text*TEXTURE*IMAGE SET " + text1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$Side" + WhichSide + "$Sub_Header$Text*TEXTURE*IMAGE SET " + text1Path 
									+ inning.getBatting_team().getTeamBadge() +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$Side" + WhichSide + "$ScoreGrp$Text*TEXTURE*IMAGE SET " + text1Path 
									+ inning.getBatting_team().getTeamBadge() +"\0", print_writers);

							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$img_Base2*TEXTURE*IMAGE SET IMAGE*/Default/Essentials/Textures/Color01\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Base01*TEXTURE*IMAGE SET " + base1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Base02*TEXTURE*IMAGE SET " + base2Path + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
							
							break;
						}
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$txt_Header*GEOM*TEXT SET " + battingCard.getPlayer().getTicker_name()+ "\0", print_writers);
						
						break;
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET " + logoPath + inning.getBatting_team().getTeamBadge() + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					
					switch (whatToProcess.split(",")[3].toUpperCase()) {
					case "SCORE":
						switch (config.getBroadcaster()) {
						case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "THIS MATCH", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$English$StatHead1*GEOM*TEXT SET ", 
									config, Constants.TG20, print_writers, foreignLanguageData);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET THIS MATCH\0", print_writers);
							break;
						}
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Seperator*ACTIVE SET 1\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Score*GEOM*TEXT SET " + battingCard.getRuns() 
								+ (battingCard.getStatus().equalsIgnoreCase(CricketUtil.NOT_OUT)?"*":"") + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls*GEOM*TEXT SET " + battingCard.getBalls() + "\0", print_writers);
						break;
					case "STRIKERATE":
						switch (config.getBroadcaster()) {
						case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "STRIKE RATE", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$English$StatHead1*GEOM*TEXT SET ", 
									config, Constants.TG20, print_writers, foreignLanguageData);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET STRIKE RATE \0", print_writers);
							break;
						}
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
								+ CricketFunctions.generateStrikeRate(battingCard.getRuns(), battingCard.getBalls(), 1) + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0", print_writers);				
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls*GEOM*TEXT SET \0", print_writers);
						break;
					
					case "BOUNDARY":
						switch (config.getBroadcaster()) {
						case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "FOURS", "", null, 1,foreignLanguageDataList);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "/", "", null, 2,foreignLanguageDataList);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "SIXES", "", null, 3,foreignLanguageDataList);
							
							foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$English$StatHead1*GEOM*TEXT SET ", 
									config, Constants.TG20, print_writers, foreignLanguageData);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET FOURS/SIXES \0", print_writers);
							break;
						}
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
								+ battingCard.getFours() + "/" + battingCard.getSixes() + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls*GEOM*TEXT SET \0", print_writers);
						break;
					case "BOUNDARY_PERCENT":
					    int fours = battingCard.getFours();
					    int sixes = battingCard.getSixes();
					    int totalRuns = battingCard.getRuns();
					    int boundaryRuns = (fours * 4) + (sixes * 6);
					    double boundaryPercent = 0;
					    if (totalRuns > 0) {
					        boundaryPercent = (boundaryRuns * 100.0) / totalRuns;
					    }
					   
					    switch (config.getBroadcaster()) {
						case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "BOUNDARY", "", null, 1,foreignLanguageDataList);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "%", "", null, 2,foreignLanguageDataList);
							
							foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$English$StatHead1*GEOM*TEXT SET ", 
									config, Constants.TG20, print_writers, foreignLanguageData);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET BOUNDARY % \0", print_writers);
							break;
						}
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
								+ String.format("%.0f", boundaryPercent) + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls*GEOM*TEXT SET \0", print_writers);
					    break;
					}
					break;
				}
				
				break;
			case "Control_Shift_V":
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$Header$select_Language*FUNCTION*Omo*vis_con SET ", 
							config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, bowlingCard.getPlayer().getTicker_name(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$Header$English$txt_Header*GEOM*TEXT SET ", 
							config, Constants.ILT20, print_writers, foreignLanguageData);
					
					if(inning.getBowling_team().getTeamBadge().equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$img_Text1*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2 + "SW" + "\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$img_Text1*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1 + inning.getBowling_team().getTeamBadge() + "\0", print_writers);
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1 + inning.getBowling_team().getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2 + inning.getBowling_team().getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Base$img_Base3*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE3 + inning.getBowling_team().getTeamBadge() + "\0", print_writers);
						
//						switch (whatToProcess.split(",")[4].toUpperCase()) {
//						case "WITHOUT":
//							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$POP_UP$band$select_Sponsor"
//									+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
//							break;
//						case "WITH":
//							switch (whatToProcess.split(",")[3].toUpperCase()) {
//							case "FIGURE":
//								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$POP_UP$band$select_Sponsor"
//										+ "*FUNCTION*Omo*vis_con SET 1\0", print_writers);
//								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Sponsor$Base*TEXTURE*IMAGE SET "
//										+ Constants.TG20_SPONSOR + "CREADAI_MAIN" + "\0", print_writers);
//								break;
//							default:
//								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$POP_UP$band$select_Sponsor"
//										+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
//								break;
//							}
//							break;
//						}
					
					switch (whatToProcess.split(",")[3].toUpperCase()) {
					case "FIGURE":
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$select_Language"
								+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "THIS MATCH", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$English$txt_Header"
								+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
								+ bowlingCard.getWickets() +"-"+ bowlingCard.getRuns() + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " 
								+ CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + "\0", print_writers);
						
						break;

					case "ECONOMY":
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$select_Language"
								+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "ECONOMY", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$English$txt_Header"
								+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
								+ "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " 
								+ bowlingCard.getEconomyRate() + "\0", print_writers);
						break;
						
					case "DOT_PERCENT":
					    String[] Count = CricketFunctions.getScoreTypeData(CricketUtil.BOWLER, matchAllData, inning.getInningNumber(),
					            bowlingCard.getPlayerId(),"-",matchAllData.getEventFile().getEvents()).split("-");
					    int dotBalls = Integer.parseInt(Count[0]);
					    int totalBallsBowled = (bowlingCard.getOvers() * 6) + bowlingCard.getBalls();
					    double dotPercent = 0;
					    if (totalBallsBowled > 0) {
					        dotPercent = (dotBalls * 100.0) / totalBallsBowled;
					    }
					    CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$select_Language"
								+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					    foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "DOT BALL", "", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "%", "", null, 2,foreignLanguageDataList);
						
						foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$English$txt_Header"
								+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
								+ "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " 
								+ String.format("%.0f", dotPercent) + "\0", print_writers);
					    
					    break;
					}
					break;
					
				default:
					switch (config.getBroadcaster()) {
					case Constants.TG20: case Constants.APLT20:
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Text$select_Language*FUNCTION*Omo*vis_con SET ", 
								config, Constants.TG20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, bowlingCard.getPlayer().getTicker_name(), 
								"", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Text$English$txt_Header*GEOM*TEXT SET ", 
								config, Constants.TG20, print_writers, foreignLanguageData);
						
						switch (whatToProcess.split(",")[4].toUpperCase()) {
						case "WITHOUT":
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$POP_UP$band$select_Sponsor"
									+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
							break;
						case "WITH":
							switch (whatToProcess.split(",")[3].toUpperCase()) {
							case "FIGURE":
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$POP_UP$band$select_Sponsor"
										+ "*FUNCTION*Omo*vis_con SET 1\0", print_writers);
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Sponsor$Base*TEXTURE*IMAGE SET "
										+ Constants.TG20_SPONSOR + "CREADAI_MAIN" + "\0", print_writers);
								break;
							default:
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select$POP_UP$band$select_Sponsor"
										+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
								break;
							}
							break;
						}
						break;
					default:
						switch (config.getBroadcaster()) {
						case Constants.TEST_T20:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$img_RightBase*TEXTURE*IMAGE SET " 
						+ Constants.TEST_T20_RIGHTBASE + 
									IndexController.whichBase +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$img_Base1*TEXTURE*IMAGE SET " 
									+ Constants.TEST_T20_BASE1  + 
									(IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") +"\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$img_base1*TEXTURE*IMAGE SET " 
							+ Constants.TEST_T20_BASE1 
									+ IndexController.whichBase +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$img_base2*TEXTURE*IMAGE SET " 
									+ Constants.TEST_T20_BASE2 
									+ IndexController.whichBase +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$img_base1_Mask*TEXTURE*IMAGE SET " 
									+ Constants.TEST_T20_BASE1 
									+ IndexController.whichBase +"\0", print_writers);
							
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 
									+ (IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$ScoreGrp$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 
									+ (IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") +"\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Base1*TEXTURE*IMAGE SET " 
									+ base1Path  + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
							
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Base*TEXTURE*IMAGE SET " + base1Path + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Text*TEXTURE*IMAGE SET " + text1Path  + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$Side" + WhichSide + "$Sub_Header$Text*TEXTURE*IMAGE SET " + text1Path 
									+ inning.getBatting_team().getTeamBadge() +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$Side" + WhichSide + "$ScoreGrp$Text*TEXTURE*IMAGE SET " + text1Path 
									+ inning.getBatting_team().getTeamBadge() +"\0", print_writers);

							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$img_Base2*TEXTURE*IMAGE SET IMAGE*/Default/Essentials/Textures/Color01\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Base01*TEXTURE*IMAGE SET " + base1Path  + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Base02*TEXTURE*IMAGE SET " + base2Path + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
							
							break;
						}
						
						
//						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Base*TEXTURE*IMAGE SET " + base1Path + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
//						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Text*TEXTURE*IMAGE SET " + text1Path  + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
//						
//						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$Side" + WhichSide + "$Sub_Header$Text*TEXTURE*IMAGE SET " + text1Path 
//								+ inning.getBowling_team().getTeamBadge() +"\0", print_writers);
//						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$Side" + WhichSide + "$ScoreGrp$Text*TEXTURE*IMAGE SET " + text1Path 
//								+ inning.getBowling_team().getTeamBadge() +"\0", print_writers);
	//
//						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$img_Base2*TEXTURE*IMAGE SET IMAGE*/Default/Essentials/Textures/Color01\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$txt_Header*GEOM*TEXT SET " 
								+ bowlingCard.getPlayer().getTicker_name()+ "\0", print_writers);
						
						break;
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET " + logoPath + inning.getBowling_team().getTeamBadge() + "\0", print_writers);
					
//					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Base01*TEXTURE*IMAGE SET " + base1Path + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
//					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Base02*TEXTURE*IMAGE SET " + base2Path  + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					
					switch (whatToProcess.split(",")[3].toUpperCase()) {
					case "FIGURE":
						switch (config.getBroadcaster()) {
						case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "THIS MATCH", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$English$StatHead1*GEOM*TEXT SET ", 
									config, Constants.TG20, print_writers, foreignLanguageData);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET THIS MATCH\0", print_writers);
							break;
						}
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Seperator*ACTIVE SET 1\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Score"
								+ "*GEOM*TEXT SET " + bowlingCard.getWickets() +"-"+ bowlingCard.getRuns() + "\0", print_writers);
						
						switch (config.getBroadcaster()) {
						case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls"
									+ "*GEOM*TEXT SET " + CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + "\0", print_writers);
							break;
						case Constants.TRI_SERIES:  case Constants.MT20:
							if(bowlingCard.getOvers() == 0 && bowlingCard.getBalls() >= 0) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls*GEOM*TEXT SET " 
										+ CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + " OVERS" + "\0", print_writers);
							}else if(bowlingCard.getOvers() == 1 && bowlingCard.getBalls() == 0) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls*GEOM*TEXT SET " 
										+ CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + " OVER" + "\0", print_writers);
							}else if(bowlingCard.getOvers() == 1 && bowlingCard.getBalls() > 0) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls*GEOM*TEXT SET " 
										+ CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + " OVERS" + "\0", print_writers);
							}else {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls*GEOM*TEXT SET " 
										+ CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + " OVERS" + "\0", print_writers);
							}
							break;
						}
						break;

					case "ECONOMY":
						switch (config.getBroadcaster()) {
						case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "ECONOMY", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$English$StatHead1*GEOM*TEXT SET ", 
									config, Constants.TG20, print_writers, foreignLanguageData);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$StatHead1"
									+ "*GEOM*TEXT SET ECONOMY \0", print_writers);
							break;
						}
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Score"
								+ "*GEOM*TEXT SET " + bowlingCard.getEconomyRate() + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls"
								+ "*GEOM*TEXT SET \0", print_writers);
						break;
						
					case "DOT_PERCENT":
					    String[] Count = CricketFunctions.getScoreTypeData(CricketUtil.BOWLER, matchAllData, inning.getInningNumber(),
					            bowlingCard.getPlayerId(),"-",matchAllData.getEventFile().getEvents()).split("-");
					    int dotBalls = Integer.parseInt(Count[0]);
					    int totalBallsBowled = (bowlingCard.getOvers() * 6) + bowlingCard.getBalls();
					    double dotPercent = 0;
					    if (totalBallsBowled > 0) {
					        dotPercent = (dotBalls * 100.0) / totalBallsBowled;
					    }
					    
					    switch (config.getBroadcaster()) {
						case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "DOT BALL", "", null, 1,foreignLanguageDataList);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "%", "", null, 2,foreignLanguageDataList);
							
							foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$English$StatHead1*GEOM*TEXT SET ", 
									config, Constants.TG20, print_writers, foreignLanguageData);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET DOT BALL %\0", print_writers);
							break;
						}
					    
					    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
								+ String.format("%.0f", dotPercent) + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls*GEOM*TEXT SET \0", print_writers);
					    break;
					}
					break;
				}
				break;
				
			case "g":
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Select*FUNCTION*Omo*vis_con SET 3\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1  + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2  + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
					
					if(inning.getBowling_team().getTeamBadge().equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2  + "SW" +"\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1  + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
					}
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language"
							+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.FULLNAME, multilanguagedata, bowlingCard.getPlayer().getFull_name(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info01"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, 
							String.valueOf(bowlingCard.getWickets() + "-" + bowlingCard.getRuns()), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info03"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, String.valueOf(CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls())), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info04"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "ECONOMY", "", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, ": ", "", null, 2,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, bowlingCard.getEconomyRate(), 
							"", null, 3,foreignLanguageDataList);
					
					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info02"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					break;
				default:
					//for other
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug" + "$Logo$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path  + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug" + "$Logo$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path  + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$img_Badges*TEXTURE*IMAGE SET " 
							+ logoPath + inning.getBowling_team().getTeamBadge()+"\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 4\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SelectInfo*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SponsorLogo$select_Sponsor"
							+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					break;
				}
				
				switch (config.getBroadcaster()) {
				case Constants.TRI_SERIES:  case Constants.MT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$BaseGrp" + 
							"$img_Text1*TEXTURE*IMAGE SET " + text1Path  + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
					break;
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info03" 
							+ "*GEOM*TEXT SET " + bowlingCard.getWickets() + "-" + bowlingCard.getRuns() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info04" 
							+ "*GEOM*TEXT SET  " + CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + "\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, bowlingCard.getPlayer().getTicker_name(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "English$Info01*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "ECONOMY", "", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, ": ", "", null, 2,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, bowlingCard.getEconomyRate(), 
							"", null, 3,foreignLanguageDataList);
					
					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "English$Info02*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info01" 
							+ "*GEOM*TEXT SET " + bowlingCard.getPlayer().getTicker_name() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info03" 
							+ "*GEOM*TEXT SET " + bowlingCard.getWickets() + "-" + bowlingCard.getRuns() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info04" 
							+ "*GEOM*TEXT SET  " + CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + " OVERS" + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info02" 
							+ "*GEOM*TEXT SET " +"ECONOMY:  " + bowlingCard.getEconomyRate() + "\0", print_writers);
					break;
				}
				break;
				
			case "y":
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Select*FUNCTION*Omo*vis_con SET 3\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					
					if(inning.getBatting_team().getTeamBadge().equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2  + "SW" +"\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					}
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language"
							+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.FULLNAME, multilanguagedata, battingCard.getPlayer().getFull_name(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info01"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, 
							String.valueOf(battingCard.getRuns() + (battingCard.getStatus().equalsIgnoreCase(CricketUtil.NOT_OUT)?"*":"")), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info03"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, String.valueOf(battingCard.getBalls()), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info04"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					
					if(battingCard.getSixes() != 0 && battingCard.getFours() != 0) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "FOURS", "", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, ": ", "", null, 2,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, String.valueOf(battingCard.getFours()), 
								"", null, 3,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "SIXES", "", null, 4,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, ": ", "", null, 5,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, String.valueOf(battingCard.getSixes()), 
								"", null, 6,foreignLanguageDataList);
					}else if(battingCard.getFours() != 0) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "FOURS", "", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, ": ", "", null, 2,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, String.valueOf(battingCard.getFours()), 
								"", null, 3,foreignLanguageDataList);
					}else if(battingCard.getSixes() != 0) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "SIXES", "", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, ": ", "", null, 2,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, String.valueOf(battingCard.getSixes()), 
								"", null, 3,foreignLanguageDataList);
					}else {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "STRIKE RATE", "", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, ": ", "", null, 2,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, CricketFunctions.generateStrikeRate(battingCard.getRuns(), 
								battingCard.getBalls(), 1), "", null, 3,foreignLanguageDataList);
					}
					
					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info02"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					break;
				default:
					// for others
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug" + "$Logo$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug" + "$Logo$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$img_Badges*TEXTURE*IMAGE SET " 
							+ logoPath + inning.getBatting_team().getTeamBadge()+"\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 4\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SelectInfo*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SponsorLogo$select_Sponsor"
							+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info03*GEOM*TEXT SET " 
							+ battingCard.getRuns() + (battingCard.getStatus().equalsIgnoreCase(CricketUtil.NOT_OUT)?"*":"") + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info04" 
							+ "*GEOM*TEXT SET  " + battingCard.getBalls() + "\0", print_writers);
					break;
				}
				
				switch (config.getBroadcaster()) {
				case Constants.TRI_SERIES:  case Constants.MT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$BaseGrp" + 
							"$img_Text1*TEXTURE*IMAGE SET " + text1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					break;
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, battingCard.getPlayer().getTicker_name(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "English$Info01*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					
					if(battingCard.getSixes() != 0 && battingCard.getFours() != 0) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "FOURS", "", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, ": ", "", null, 2,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, String.valueOf(battingCard.getFours()), 
								"", null, 3,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "SIXES", "", null, 4,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, ": ", "", null, 5,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, String.valueOf(battingCard.getSixes()), 
								"", null, 6,foreignLanguageDataList);
					}else if(battingCard.getFours() != 0) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "FOURS", "", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, ": ", "", null, 2,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, String.valueOf(battingCard.getFours()), 
								"", null, 3,foreignLanguageDataList);
					}else if(battingCard.getSixes() != 0) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "SIXES", "", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, ": ", "", null, 2,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, String.valueOf(battingCard.getSixes()), 
								"", null, 3,foreignLanguageDataList);
					}else {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "STRIKE RATE", "", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, ": ", "", null, 2,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, CricketFunctions.generateStrikeRate(battingCard.getRuns(), 
								battingCard.getBalls(), 1), "", null, 3,foreignLanguageDataList);
					}
					
					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "English$Info02*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info01" 
							+ "*GEOM*TEXT SET " + battingCard.getPlayer().getTicker_name() + "\0", print_writers);

					if(battingCard.getSixes() != 0 && battingCard.getFours() != 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info02" 
								+ "*GEOM*TEXT SET " +"FOURS:  " + battingCard.getFours() + "   SIXES:  "  + battingCard.getSixes() + "\0", print_writers);
					}else if(battingCard.getFours() != 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info02" 
								+ "*GEOM*TEXT SET " +"FOURS:  " + battingCard.getFours() + "\0", print_writers);
					}else if(battingCard.getSixes() != 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info02" 
								+ "*GEOM*TEXT SET " + "SIXES:  " + battingCard.getSixes() + "\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info02" 
								+ "*GEOM*TEXT SET " + "STRIKE RATE: " + CricketFunctions.generateStrikeRate(battingCard.getRuns(), battingCard.getBalls(), 1) + "\0", print_writers);
					}
					break;
				}
				
				break;
			case "Shift_F":
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					
					if(inning.getBatting_team().getTeamBadge().equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2  + "SW" +"\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					}
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language"
							+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, battingCard.getPlayer().getTicker_name(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info01"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					if(battingCard.getWasHowOutFielderSubstitute() != null) {
						if(battingCard.getWasHowOutFielderSubstitute().equalsIgnoreCase("NO")) {
							howOut = CricketFunctions.generateBattingCardForeignLanguage(battingCard.getHowOut(), battingCard.getHowOutPartOne(), battingCard.getHowOutPartTwo(), 
									"", multilanguagedata);
						}else {
							howOut = CricketFunctions.generateBattingCardForeignLanguage(battingCard.getHowOut(), battingCard.getHowOutPartOne(), battingCard.getHowOutPartTwo(), 
									battingCard.getHowOutText(), multilanguagedata);
						}
					}else {
						howOut = CricketFunctions.generateBattingCardForeignLanguage(battingCard.getHowOut(), battingCard.getHowOutPartOne(), battingCard.getHowOutPartTwo(), 
								"", multilanguagedata);
					}
					
					foreignLanguageData.add(new ForeignLanguageData(howOut.getEnglishText().replace("|", ""), howOut.getHindiText().replace("|", ""), howOut.getTamilText().replace("|", ""), 
							howOut.getTeluguText().replace("|", "")));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info02"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "", String.valueOf(battingCard.getRuns()), null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info03"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "", String.valueOf(battingCard.getBalls()), null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Single$DataGrpAll$select_Language$English$Info04"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					break;
				default:
					//for others
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug" + "$Logo$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug" + "$Logo$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$img_Badges*TEXTURE*IMAGE SET " 
							+ logoPath + inning.getBatting_team().getTeamBadge()+"\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 4\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SelectInfo*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SponsorLogo$select_Sponsor"
							+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info03*GEOM*TEXT SET "+ battingCard.getRuns() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info04*GEOM*TEXT SET "+ battingCard.getBalls() +"\0", print_writers);
					break;
				}
				
				switch (config.getBroadcaster()) {
				case Constants.TRI_SERIES:  case Constants.MT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$BaseGrp" + 
							"$img_Text1*TEXTURE*IMAGE SET " + text1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					break;
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, battingCard.getPlayer().getTicker_name(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "English$Info01*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					
					if(battingCard.getWasHowOutFielderSubstitute() != null) {
						if(battingCard.getWasHowOutFielderSubstitute().equalsIgnoreCase("NO")) {
							howOut = CricketFunctions.generateBattingCardForeignLanguage(battingCard.getHowOut(), battingCard.getHowOutPartOne(), battingCard.getHowOutPartTwo(), 
									"", multilanguagedata);
						}else {
							howOut = CricketFunctions.generateBattingCardForeignLanguage(battingCard.getHowOut(), battingCard.getHowOutPartOne(), battingCard.getHowOutPartTwo(), 
									battingCard.getHowOutText(), multilanguagedata);
						}
					}else {
						howOut = CricketFunctions.generateBattingCardForeignLanguage(battingCard.getHowOut(), battingCard.getHowOutPartOne(), battingCard.getHowOutPartTwo(), 
								"", multilanguagedata);
					}
					
					foreignLanguageData.add(new ForeignLanguageData(howOut.getEnglishText().replace("|", ""), howOut.getHindiText().replace("|", ""), howOut.getTamilText().replace("|", ""), 
							howOut.getTeluguText().replace("|", "")));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "English$Info02*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info01*GEOM*TEXT SET " 
							+ battingCard.getPlayer().getTicker_name() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info02*GEOM*TEXT SET "
							+ battingCard.getHowOutText() +"\0", print_writers);
					
					break;
				}
				break;
			case "Shift_O":
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Select*FUNCTION*Omo*vis_con SET 3\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					
					if(inning.getBatting_team().getTeamBadge().equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2  + "SW" +"\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					}
					
					switch(sponsor.toUpperCase()) {
					case "WITHOUT":
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SponsorLogo$select_Sponsor"
								+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						break;
					case "WITH":
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SponsorLogo$select_Sponsor"
								+ "*FUNCTION*Omo*vis_con SET 1\0", print_writers);
						break;
					}
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language"
							+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, battingCard.getPlayer().getTicker_name(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info01"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					if(battingCard.getWasHowOutFielderSubstitute() != null) {
						if(battingCard.getWasHowOutFielderSubstitute().equalsIgnoreCase("NO")) {
							howOut = CricketFunctions.generateBattingCardForeignLanguage(battingCard.getHowOut(), battingCard.getHowOutPartOne(), battingCard.getHowOutPartTwo(), 
									"", multilanguagedata);
						}else {
							howOut = CricketFunctions.generateBattingCardForeignLanguage(battingCard.getHowOut(), battingCard.getHowOutPartOne(), battingCard.getHowOutPartTwo(), 
									battingCard.getHowOutText(), multilanguagedata);
						}
					}else {
						howOut = CricketFunctions.generateBattingCardForeignLanguage(battingCard.getHowOut(), battingCard.getHowOutPartOne(), battingCard.getHowOutPartTwo(), 
								"", multilanguagedata);
					}
					
					foreignLanguageData.add(new ForeignLanguageData(howOut.getEnglishText().replace("|", ""), howOut.getHindiText().replace("|", ""), howOut.getTamilText().replace("|", ""), 
							howOut.getTeluguText().replace("|", "")));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info02"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, String.valueOf(battingCard.getRuns()), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info03"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, 
							String.valueOf(battingCard.getBalls()), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info04"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					break;
				default:
					// for others
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug" + "$Logo$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug" + "$Logo$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$img_Badges*TEXTURE*IMAGE SET " 
							+ logoPath + inning.getBatting_team().getTeamBadge()+"\0", print_writers);
					
					switch(sponsor.toUpperCase()) {
					case "WITHOUT":
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SponsorLogo$select_Sponsor"
								+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						break;
					case "WITH":
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SponsorLogo$select_Sponsor"
								+ "*FUNCTION*Omo*vis_con SET 1\0", print_writers);
						break;
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 4\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SelectInfo*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info03" 
							+ "*GEOM*TEXT SET " + battingCard.getRuns() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info04" 
							+ "*GEOM*TEXT SET  " + battingCard.getBalls() + "\0", print_writers);
					break;
				}
				
				switch (config.getBroadcaster()) {
				case Constants.TRI_SERIES:  case Constants.MT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$BaseGrp" + 
							"$img_Text1*TEXTURE*IMAGE SET " + text1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					break;
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, battingCard.getPlayer().getTicker_name(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "English$Info01*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					
					if(battingCard.getWasHowOutFielderSubstitute() != null) {
						if(battingCard.getWasHowOutFielderSubstitute().equalsIgnoreCase("NO")) {
							howOut = CricketFunctions.generateBattingCardForeignLanguage(battingCard.getHowOut(), battingCard.getHowOutPartOne(), battingCard.getHowOutPartTwo(), 
									"", multilanguagedata);
						}else {
							howOut = CricketFunctions.generateBattingCardForeignLanguage(battingCard.getHowOut(), battingCard.getHowOutPartOne(), battingCard.getHowOutPartTwo(), 
									battingCard.getHowOutText(), multilanguagedata);
						}
					}else {
						howOut = CricketFunctions.generateBattingCardForeignLanguage(battingCard.getHowOut(), battingCard.getHowOutPartOne(), battingCard.getHowOutPartTwo(), 
								"", multilanguagedata);
					}
					
					foreignLanguageData.add(new ForeignLanguageData(howOut.getEnglishText().replace("|", ""), howOut.getHindiText().replace("|", ""), howOut.getTamilText().replace("|", ""), 
							howOut.getTeluguText().replace("|", "")));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "English$Info02*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info01" 
							+ "*GEOM*TEXT SET " + battingCard.getPlayer().getTicker_name() + "\0", print_writers);
					
					if(battingCard.getHowOut().equalsIgnoreCase(CricketUtil.RUN_OUT)) {
						if(battingCard.getWasHowOutFielderSubstitute() != null && battingCard.getWasHowOutFielderSubstitute().equalsIgnoreCase(CricketUtil.YES)) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info02" 
									+ "*GEOM*TEXT SET " + "run out " + " (sub - " + battingCard.getHowOutFielder().getTicker_name() + ")" + "\0", print_writers);
						} else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info02" 
									+ "*GEOM*TEXT SET " + "run out (" + battingCard.getHowOutFielder().getTicker_name() + ")" + "\0", print_writers);
						}
					}else if(battingCard.getHowOut().equalsIgnoreCase(CricketUtil.STUMPED)) {
						if(battingCard.getWasHowOutFielderSubstitute() != null && battingCard.getWasHowOutFielderSubstitute().equalsIgnoreCase(CricketUtil.YES)) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info02" 
									+ "*GEOM*TEXT SET " + "st" +  " (sub - " + battingCard.getHowOutFielder().getTicker_name() + ")  b " + 
									battingCard.getHowOutBowler().getTicker_name() + "\0", print_writers);
						} else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info02" 
									+ "*GEOM*TEXT SET " + "st " + battingCard.getHowOutFielder().getTicker_name() + "  b " + 
									battingCard.getHowOutBowler().getTicker_name() + "\0", print_writers);
						}
					}else if(battingCard.getHowOut().equalsIgnoreCase(CricketUtil.CAUGHT)) {
						if(battingCard.getWasHowOutFielderSubstitute() != null && battingCard.getWasHowOutFielderSubstitute().equalsIgnoreCase(CricketUtil.YES)) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info02" 
									+ "*GEOM*TEXT SET " + "c" +  " (sub - " + battingCard.getHowOutFielder().getTicker_name() + ")  b " + 
									battingCard.getHowOutBowler().getTicker_name() + "\0", print_writers);
						} else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info02" 
									+ "*GEOM*TEXT SET " + "c " + battingCard.getHowOutFielder().getTicker_name() + "  b " + 
									battingCard.getHowOutBowler().getTicker_name() + "\0", print_writers);
						}
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info02" 
								+ "*GEOM*TEXT SET " + battingCard.getHowOutText() + "\0", print_writers);
					}
					
					break;
				}
				break;
			case "Control_k":
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Select*FUNCTION*Omo*vis_con SET 3\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					
					if(inning.getBatting_team().getTeamBadge().equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2  + "SW" +"\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					}
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language"
							+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "CURRENT PARTNERSHIP", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info01"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, partnership.getFirstPlayer().getTicker_name(), 
							"", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (partnership.getPartnershipNumber()== 0 ? "" : 
							partnership.getFirstBatterRuns() + " ("+partnership.getFirstBatterBalls()+")  |   "), "", null, 2,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, partnership.getSecondPlayer().getTicker_name(), 
							"", null, 3,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (partnership.getPartnershipNumber()== 0 ? "" : 
							partnership.getSecondBatterRuns() + " ("+partnership.getSecondBatterBalls()+")"), "", null, 4,foreignLanguageDataList);
					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info02"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (partnership.getPartnershipNumber()==0 ? "": partnership.getTotalRuns() 
							+ "*"), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info03"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, 
							(partnership.getPartnershipNumber()==0 ? "" : "(" + partnership.getTotalBalls() + ")"), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info04"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					break;
				default:
					// for others
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Logo$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Logo$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$img_Badges*TEXTURE*IMAGE SET "
							+ logoPath  +inning.getBatting_team().getTeamBadge()+"\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select" 
							+ "*FUNCTION*Omo*vis_con SET 3\0", print_writers);
					break;
				}
				
				switch (config.getBroadcaster()) {
				case Constants.TRI_SERIES:  case Constants.MT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$BaseGrp$img_Text1*TEXTURE*IMAGE SET " 
							+ text1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					break;
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "CURRENT", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
							+ "English$Info01*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "P'SHIP", "", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, ": ", "", null, 2,foreignLanguageDataList);
					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
							+ "English$Info02*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, partnership.getFirstPlayer().getTicker_name(), 
							"", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (partnership.getPartnershipNumber()== 0 ? "" : 
							partnership.getFirstBatterRuns() + " ("+partnership.getFirstBatterBalls()+")"), "", null, 2,foreignLanguageDataList);
					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
							+ "English$Info03*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, partnership.getSecondPlayer().getTicker_name(), 
							"", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (partnership.getPartnershipNumber()== 0 ? "" : 
							partnership.getSecondBatterRuns() + " ("+partnership.getSecondBatterBalls()+")"), "", null, 2,foreignLanguageDataList);
					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
							+ "English$Info05*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (partnership.getPartnershipNumber()==0 ? "": partnership.getTotalRuns() 
							+ "* (" + partnership.getTotalBalls() + ")"), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
							+ "English$Info04*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Info01" 
							+ "*GEOM*TEXT SET CURRENT \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Info02" 
							+ "*GEOM*TEXT SET P'SHIP: \0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Info03*GEOM*TEXT SET " 
							+ partnership.getFirstPlayer().getTicker_name() + " " + (partnership.getPartnershipNumber()== 0 ? "" : partnership.getFirstBatterRuns()
							+ " ("+partnership.getFirstBatterBalls()+")") + " \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Info05*GEOM*TEXT SET " 
							+ partnership.getSecondPlayer().getTicker_name() + " " + (partnership.getPartnershipNumber()== 0 ? "" : partnership.getSecondBatterRuns()
							+ " ("+partnership.getSecondBatterBalls()+")")+ " \0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Info04*GEOM*TEXT SET " 
							+ (partnership.getPartnershipNumber()==0 ? "": partnership.getTotalRuns() + "* (" + partnership.getTotalBalls() + ")") + " \0", print_writers);
					break;
				}

				break;
			case "h":
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Select*FUNCTION*Omo*vis_con SET 3\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					
					if(inning.getBatting_team().getTeamBadge().equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2  + "SW" +"\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					}
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language"
							+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "HIGHLIGHTS", 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info01"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.FULLNAME, multilanguagedata, 
							inning.getBatting_team().getTeamName1(), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info02"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, 
							CricketFunctions.getTeamScore(inning, "-", false), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info03"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, 
							String.valueOf(CricketFunctions.OverBalls(inning.getTotalOvers(), inning.getTotalBalls())), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info04"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					break;
				default:
					// for others
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug" + "$Logo$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug" + "$Logo$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$img_Badges*TEXTURE*IMAGE SET " 
							+ logoPath + inning.getBatting_team().getTeamBadge()+"\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 4\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SelectInfo*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$SponsorLogo$select_Sponsor"
							+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					break;
				}
				
				switch (config.getBroadcaster()) {
				case Constants.TRI_SERIES:  case Constants.MT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$BaseGrp" + 
							"$img_Text1*TEXTURE*IMAGE SET " + text1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					break;
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info04" 
							+ "*GEOM*TEXT SET  " + CricketFunctions.OverBalls(inning.getTotalOvers(), inning.getTotalBalls()) + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info03" 
							+ "*GEOM*TEXT SET " + CricketFunctions.getTeamScore(inning, "-", false) + "\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "HIGHLIGHTS", 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "English$Info01*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_4, multilanguagedata, 
							inning.getBatting_team().getTeamName1(), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$PlayerNameGrp$"
							+ "English$Info02*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info01" 
							+ "*GEOM*TEXT SET HIGHLIGHTS\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info02" 
							+ "*GEOM*TEXT SET " + (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES) ? inning.getBatting_team().getTeamName3() 
						    	    : inning.getBatting_team().getTeamName1()) + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info04" 
							+ "*GEOM*TEXT SET  " + CricketFunctions.OverBalls(inning.getTotalOvers(), inning.getTotalBalls()) + "\0", print_writers);
					if (inning.getTotalWickets() >= 10) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info03" 
								+ "*GEOM*TEXT SET " + inning.getTotalRuns() + "\0", print_writers);
					} else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$PowerPlayBug$Info03" 
								+ "*GEOM*TEXT SET " + inning.getTotalRuns()+ "-"+ inning.getTotalWickets() + "\0", print_writers);
					}
					break;
				}
				break;	
			case "k":
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Select*FUNCTION*Omo*vis_con SET 3\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1  + (bug.getSponsor() != null ? bug.getSponsor() : "EVENT") +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2  + (bug.getSponsor() != null ? bug.getSponsor() : "EVENT") +"\0", print_writers);
					
					if((bug.getSponsor() != null ? bug.getSponsor() : "EVENT").equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2  + "SW" +"\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1  + (bug.getSponsor() != null ? bug.getSponsor() : "EVENT") +"\0", print_writers);
					}
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language"
							+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (bug.getText1() != null ? 
							bug.getText1() : ""), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info01"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (bug.getText2() != null ? 
							bug.getText2() : ""), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info02"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (bug.getText3() != null ? 
							bug.getText3() : ""), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info03"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (bug.getText4() != null ? 
							bug.getText4() : ""), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info04"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					break;
				default:
					//for others
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					break;
				}
				
				switch (config.getBroadcaster()) {
				case Constants.TRI_SERIES:  case Constants.MT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path + (bug.getSponsor() != null ? bug.getSponsor() : "EVENT") +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path + (bug.getSponsor() != null ? bug.getSponsor() : "EVENT") +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$BaseGrp$img_Text1*TEXTURE*IMAGE SET " 
							+ text1Path + (bug.getSponsor() != null ? bug.getSponsor() : "EVENT") +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Badges*TEXTURE*IMAGE SET "
							+ logoPath + (bug.getSponsor() != null ? bug.getSponsor() : "EVENT") +"\0", print_writers);
					break;
				case Constants.TEST_T20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Logo$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path  +  (bug.getSponsor() != null ? bug.getSponsor() : "EVENT")  +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Badges*TEXTURE*IMAGE SET "
							+ logoPath + (bug.getSponsor() != null ? bug.getSponsor() : "EVENT") +"\0", print_writers);
					break;
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path + (bug.getSponsor() != null ? bug.getSponsor() : "EVENT") +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path + (bug.getSponsor() != null ? bug.getSponsor() : "EVENT") +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Badges*TEXTURE*IMAGE SET "
							+ logoPath + (bug.getSponsor() != null ? bug.getSponsor() : "EVENT") +"\0", print_writers);
					break;
				}
				
				switch (config.getBroadcaster()) {
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (bug.getText4() != null ? 
							bug.getText4() : ""), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$"
							+ "English$Info04*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (bug.getText3() != null ? 
							bug.getText3() : ""), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$"
							+ "English$Info03*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (bug.getText2() != null ? 
							bug.getText2() : ""), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$"
							+ "English$Info02*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (bug.getText1() != null ? 
							bug.getText1() : ""), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$"
							+ "English$Info01*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$English$Info01*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$English$Info03*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$English$Info02*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$English$Info04*ACTIVE SET 1\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$Telugu$Info01*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$Telugu$Info03*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$Telugu$Info02*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$PlayerNameGrp$Telugu$Info04*ACTIVE SET 1\0", print_writers);

					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info04*GEOM*TEXT SET " 
							+ (bug.getText4() != null ? bug.getText4() : "") +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info03*GEOM*TEXT SET " 
							+ (bug.getText3() != null ? bug.getText3() : "") +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info02*GEOM*TEXT SET " 
							+ (bug.getText2() != null ? bug.getText2() : "") +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info01*GEOM*TEXT SET " 
							+ (bug.getText1() != null ? bug.getText1() : "") +"\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info04*ACTIVE SET "
							+ (bug.getText4() != null ? "1" : "0") + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info03*ACTIVE SET "
							+ (bug.getText3() != null ? "1" : "0") + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info02*ACTIVE SET "
							+ (bug.getText2() != null ? "1" : "0") + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info01*ACTIVE SET "
							+ (bug.getText1() != null ? "1" : "0") + "\0", print_writers);
					break;
				}
				break;
			case "Alt_p":
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$TossBug$ShiftForNameSuper$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1  + team.getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$TossBug$ShiftForNameSuper$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2  + team.getTeamBadge() +"\0", print_writers);
					
					if(team.getTeamBadge().equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$TossBug$ShiftForNameSuper$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2  + "SW" +"\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$TossBug$ShiftForNameSuper$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1  + team.getTeamBadge() +"\0", print_writers);
					}
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$TossBug$ShiftForNameSuper$DataGrpAll$select_Language"
							+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, "", multilanguagedata,team.getTeamName1(), "", null, 1, foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "WON THE TOSS & CHOSE TO " + 
							whatToProcess.split(",")[3], "", null, 2, foreignLanguageDataList);
					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$TossBug$ShiftForNameSuper$DataGrpAll$select_Language$English$Info01"
							+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					break;
					
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Toss_Bug$Side" + WhichSide + "$Single$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path  + team.getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Toss_Bug$Side" + WhichSide + "$Single$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path  + team.getTeamBadge() +"\0", print_writers);
//					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Toss_Bug$Side" + WhichSide + "$Single$BaseGrp$img_Text1*TEXTURE*IMAGE SET " 
//							+ text1Path  + team.getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Toss_Bug$Side" + WhichSide + "$Single$img_Badges*TEXTURE*IMAGE SET "
							+ logoPath  + team.getTeamBadge()+"\0", print_writers);
					
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Toss_Bug$Side" + WhichSide + "$Single$PlayerNameGrp$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, "", multilanguagedata,team.getTeamName1(), "", null, 1, foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "WON THE TOSS & CHOSE TO " + 
							whatToProcess.split(",")[3], "", null, 2, foreignLanguageDataList);
					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Toss_Bug$Side" + WhichSide + "$Single$PlayerNameGrp$English$txt_info"
							+ "*GEOM*TEXT SET ",config, Constants.TG20, print_writers, foreignLanguageData);
					break;
				default:
					switch (config.getBroadcaster()) {
					case Constants.TEST_T20:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Logo$img_Base1*TEXTURE*IMAGE SET " 
								+ base1Path  +  team.getTeamBadge() +"\0", print_writers);
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Base1*TEXTURE*IMAGE SET " 
								+ base1Path  + team.getTeamBadge() +"\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Base2*TEXTURE*IMAGE SET " 
								+ base2Path  + team.getTeamBadge() +"\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$BaseGrp$img_Text1*TEXTURE*IMAGE SET " 
								+ text1Path  + team.getTeamBadge() +"\0", print_writers);
						break;
					}

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$img_Badges*TEXTURE*IMAGE SET "
							+ logoPath  +team.getTeamBadge()+"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info03*GEOM*TEXT SET " 
							 + team.getTeamName1() + " WON THE TOSS & CHOSE TO " + whatToProcess.split(",")[2].split("-")[1] + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info01*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info02*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info03*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Single$Info04*ACTIVE SET 0\0", print_writers);
					break;
				}
				break;
			case "Shift_F4":
				switch (config.getBroadcaster()) {
				case Constants.ILT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Select*FUNCTION*Omo*vis_con SET 3\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					
					if(inning.getBatting_team().getTeamBadge().equalsIgnoreCase("SW")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT2  + "SW" +"\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$DataGrpAll$Text*TEXTURE*IMAGE SET " 
								+ Constants.ILT20_TEXT1  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					}
					
					if(partnership.getPartnershipNumber() == 0) {
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language"
								+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info01"
								+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language"
								+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (partnership.getPartnershipNumber() == 
								inning.getPartnerships().size()? "*" :""), "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info04"
								+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language"
								+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, partnership.getFirstPlayer().getTicker_name(), 
								"", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info02"
								+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language"
								+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, partnership.getSecondPlayer().getTicker_name(), 
								"", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info02"
								+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					}else {
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language"
								+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, CricketFunctions.ordinal(partnership.getPartnershipNumber()), 
								"", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "WICKET", "", null, 2,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "PARTNERSHIP", "", null, 3,foreignLanguageDataList);
						foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info01"
								+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, partnership.getFirstPlayer().getTicker_name(), 
								"", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (partnership.getPartnershipNumber()== 0 ? "" : 
								partnership.getFirstBatterRuns() + " ("+partnership.getFirstBatterBalls()+")  |  "), "", null, 2,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, partnership.getSecondPlayer().getTicker_name(), 
								"", null, 3,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (partnership.getPartnershipNumber()== 0 ? "" : 
								partnership.getSecondBatterRuns() + " ("+partnership.getSecondBatterBalls()+")"), "", null, 4,foreignLanguageDataList);
						foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Group1$Info02"
								+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						if(partnership.getPartnershipNumber() == inning.getPartnerships().size()) {
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
							
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, partnership.getTotalRuns() + 
									"*", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info03"
									+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, " (" + partnership.getTotalBalls() + ")",
									"", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info04"
									+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						}else {
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
							
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, String.valueOf(partnership.getTotalRuns()),
									"", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info03"
									+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, " (" + partnership.getTotalBalls() + ")",
									"", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$All$Double$select_Language$English$Score$Info04"
									+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						}
					}
					
					break;
				default:
					//for others
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Logo$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Logo$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$img_Badges*TEXTURE*IMAGE SET "
							+ logoPath  +inning.getBatting_team().getTeamBadge()+"\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Select" 
							+ "*FUNCTION*Omo*vis_con SET 3\0", print_writers);
					break;
				}
				
				switch (config.getBroadcaster()) {
				case Constants.TRI_SERIES:  case Constants.MT20: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$BaseGrp$img_Text1*TEXTURE*IMAGE SET " 
							+ text1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
					break;
				case Constants.TG20: case Constants.APLT20:
					if(partnership.getPartnershipNumber() == 0) {
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
								+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
								+ "English$Info01*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
								+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (partnership.getPartnershipNumber() == 
								inning.getPartnerships().size()? "*" :""), "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
								+ "English$Info04*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
								+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, partnership.getFirstPlayer().getTicker_name(), 
								"", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
								+ "English$Info04*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
								+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, partnership.getSecondPlayer().getTicker_name(), 
								"", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
								+ "English$Info04*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					}else {
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
								+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, CricketFunctions.ordinal(partnership.getPartnershipNumber()), 
								"", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "WICKET", "", null, 2,foreignLanguageDataList);
						foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
								+ "English$Info01*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
						
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, partnership.getFirstPlayer().getTicker_name(), 
								"", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (partnership.getPartnershipNumber()== 0 ? "" : 
								partnership.getFirstBatterRuns() + " ("+partnership.getFirstBatterBalls()+")"), "", null, 2,foreignLanguageDataList);
						foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
								+ "English$Info03*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
						
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, partnership.getSecondPlayer().getTicker_name(), 
								"", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, (partnership.getPartnershipNumber()== 0 ? "" : 
								partnership.getSecondBatterRuns() + " ("+partnership.getSecondBatterBalls()+")"), "", null, 2,foreignLanguageDataList);
						foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
								+ "English$Info05*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
						
						if(partnership.getPartnershipNumber() == inning.getPartnerships().size()) {
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
									+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, partnership.getTotalRuns() + 
									"* (" + partnership.getTotalBalls() + ")", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
									+ "English$Info04*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
						}else {
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
									+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, partnership.getTotalRuns() + 
									" (" + partnership.getTotalBalls() + ")", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
									+ "English$Info04*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
						}
					}
					
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "P'SHIP", "", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, ": ", "", null, 2,foreignLanguageDataList);
					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$PlayerNameGrp$"
							+ "English$Info02*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					break;
				default:
					if(partnership.getPartnershipNumber() == 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Info01*GEOM*TEXT SET  \0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Info04*GEOM*TEXT SET " 
								+(partnership.getPartnershipNumber() == inning.getPartnerships().size()? "*" :"") +" \0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Info03*GEOM*TEXT SET " 
								+ partnership.getFirstPlayer().getTicker_name() + " \0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Info05*GEOM*TEXT SET " 
								+ partnership.getSecondPlayer().getTicker_name()  + " \0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Info01*GEOM*TEXT SET " 
								+ CricketFunctions.ordinal(partnership.getPartnershipNumber())+" WICKET" +"\0", print_writers);
						if(partnership.getPartnershipNumber() == inning.getPartnerships().size()) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Info04*GEOM*TEXT SET " 
									+ partnership.getTotalRuns() + "* (" + partnership.getTotalBalls() + ")"+"\0", print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Info04*GEOM*TEXT SET "
									+ partnership.getTotalRuns() + " (" + partnership.getTotalBalls() + ")"+"\0", print_writers);
						}
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Info03*GEOM*TEXT SET " 
								+ partnership.getFirstPlayer().getTicker_name() + " "+partnership.getFirstBatterRuns()+" ("+partnership.getFirstBatterBalls()+")"+"\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide + "$Double$Info05*GEOM*TEXT SET " 
								+ partnership.getSecondPlayer().getTicker_name()  + " " + partnership.getSecondBatterRuns()+" ("+partnership.getSecondBatterBalls()+")"+"\0", print_writers);
						
					}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Bugs$Side" + WhichSide 
							+ "$Double$Info02*GEOM*TEXT SET P'SHIP: \0", print_writers);
					break;
				}
				
				break;	
			}
			break;
		}
		return Constants.OK;
	}
	public String populatePopupSubSideData(int WhichSide, String whatToProcess, MatchAllData matchAllData) {
		
		switch (config.getBroadcaster().toUpperCase()) {
		case Constants.BAN_AFG_SERIES: case Constants.WCL: case Constants.ACC: case Constants.PAK_U19: case Constants.AFG_SERIES:
			switch (whatToProcess.split(",")[0]) {
			case "Control_Shift_U_change_on":
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$band$img_Text2$txt_Header*GEOM*TEXT SET " + battingCard.getPlayer().getTicker_name() + "\0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$band$img_Text2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_TEXT2 + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$band$img_Base2*TEXTURE*IMAGE SET "+Constants.BAN_AFG_SERIES_BASE2 + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges02*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.ACC: case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$select_Flag*FUNCTION*Omo*vis_con SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET " + Constants.AFG_SERIES + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					break;
				}
				
				switch (whatToProcess.split(",")[3].toUpperCase()) {
				case "STRIKERATE":
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Sub_Header$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET " + "STRIKE RATE"+"\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " + 
							CricketFunctions.generateStrikeRate(battingCard.getRuns(), battingCard.getBalls(), 1) + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET \0",print_writers);
					break;
				case "SCORE":
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Sub_Header$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET " + battingCard.getBalls() + 
							" BALL" + CricketFunctions.Plural(battingCard.getBalls()).toUpperCase()+"\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
							+ (battingCard.getStatus().equalsIgnoreCase(CricketUtil.NOT_OUT) ? battingCard.getRuns() + "*" : battingCard.getRuns()) + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " + ""+"\0",print_writers);
					break;
				case "BOUNDARY":
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Sub_Header$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET FOURS/SIXES \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " + 
							battingCard.getFours() + "/" + battingCard.getSixes()+"\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " + "" + "\0",print_writers);
					break;	
				}
				break;
			case "Control_Shift_V_change_on":
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$band$img_Text2$txt_Header*GEOM*TEXT SET " + bowlingCard.getPlayer().getTicker_name() + "\0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$band$img_Text2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_TEXT2 + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$band$img_Base2*TEXTURE*IMAGE SET "+Constants.BAN_AFG_SERIES_BASE2 + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges02*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_LOGO + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.ACC: case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$select_Flag*FUNCTION*Omo*vis_con SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET " + Constants.AFG_SERIES + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					break;
				}
				
				switch (whatToProcess.split(",")[3].toUpperCase()) {
				case "ECONOMY":
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Sub_Header$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET " + "ECONOMY" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " + 
							bowlingCard.getEconomyRate() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET \0",print_writers);
					break;

				case "FIGURE":
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$Sub_Header$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET " + "THIS MATCH"+"\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Seperator*ACTIVE SET 1\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " + 
							bowlingCard.getWickets() +"-"+ bowlingCard.getRuns() + "\0",print_writers);
					if(bowlingCard.getOvers() == 0 && bowlingCard.getBalls() >= 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " + 
								CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + 
								" OVERS" + "\0",print_writers);
					}else if(bowlingCard.getOvers() == 1 && bowlingCard.getBalls() == 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " + 
								CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + 
								" OVER" + "\0",print_writers);
					}else if(bowlingCard.getOvers() == 1 && bowlingCard.getBalls() > 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " + 
								CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + 
								" OVERS" + "\0",print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$POP_UP$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " + 
								CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + 
								" OVERS" + "\0",print_writers);
					}
					break;
				}
				break;
			}
			break;
		case Constants.TRI_SERIES:  case Constants.MT20: case Constants.TG20: case Constants.APLT20: case Constants.ILT20:
			String logoPath, base1Path, base2Path,text1Path;
			if (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES)) {
			    logoPath = Constants.TRI_SERIES_LOGO;
			    base1Path = Constants.TRI_SERIES_BASE1;
			    base2Path = Constants.TRI_SERIES_BASE2;
			    text1Path = Constants.TRI_SERIES_TEXT1;
			} else if (config.getBroadcaster().equalsIgnoreCase(Constants.TG20) || 
					config.getBroadcaster().equalsIgnoreCase(Constants.APLT20)) {
			    logoPath = Constants.TG20_LOGO;
			    base1Path = Constants.TG20_BASE1;
			    base2Path = Constants.TG20_BASE2;
			    text1Path = Constants.TG20_TEXT1;
			} else {
			    logoPath = Constants.MT20_LOGO;
			    base1Path = Constants.MT20_BASE1;
			    base2Path = Constants.MT20_BASE2;
			    text1Path = Constants.MT20_TEXT1;
			}
			
			switch (whatToProcess.split(",")[0]) {
			case "Control_Shift_U_change_on":
				
				switch (config.getBroadcaster()) {
				case Constants.ILT20:
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$Header$select_Language*FUNCTION*Omo*vis_con SET ", 
							config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, battingCard.getPlayer().getTicker_name(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$Header$English$txt_Header*GEOM*TEXT SET ", 
							config, Constants.ILT20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$img_Text1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_TEXT1 + inning.getBatting_team().getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1 + inning.getBatting_team().getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2 + inning.getBatting_team().getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Base$img_Base3*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE3 + inning.getBatting_team().getTeamBadge() + "\0", print_writers);
					break;
				default:
					switch (config.getBroadcaster()) {
					case Constants.TG20: case Constants.APLT20:
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Text$select_Language*FUNCTION*Omo*vis_con SET ", 
								config, Constants.TG20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, battingCard.getPlayer().getTicker_name(), 
								"", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Text$English$txt_Header*GEOM*TEXT SET ", 
								config, Constants.TG20, print_writers, foreignLanguageData);
						break;
					default:
						switch (config.getBroadcaster()) {
						case Constants.TEST_T20:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$img_RightBase*TEXTURE*IMAGE SET " + Constants.TEST_T20_RIGHTBASE + 
									IndexController.whichBase +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$img_Base1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1  + 
									(IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") +"\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$img_base1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 
									+ IndexController.whichBase +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$img_base2*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE2 
									+ IndexController.whichBase +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$img_base1_Mask*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 
									+ IndexController.whichBase +"\0", print_writers);
							
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 
									+ (IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$ScoreGrp$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 
									+ (IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") +"\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Base1*TEXTURE*IMAGE SET " + base1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Base*TEXTURE*IMAGE SET " + base1Path + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Text*TEXTURE*IMAGE SET " + text1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$Side" + WhichSide + "$Sub_Header$Text*TEXTURE*IMAGE SET " + text1Path 
									+ inning.getBatting_team().getTeamBadge() +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$Side" + WhichSide + "$ScoreGrp$Text*TEXTURE*IMAGE SET " + text1Path 
									+ inning.getBatting_team().getTeamBadge() +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Base01*TEXTURE*IMAGE SET " + base1Path  + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Base02*TEXTURE*IMAGE SET " + base2Path + inning.getBatting_team().getTeamBadge() +"\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$img_Base2*TEXTURE*IMAGE SET IMAGE*/Default/Essentials/Textures/Color01\0", print_writers);
							
							break;
						}
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$txt_Header*GEOM*TEXT SET " + battingCard.getPlayer().getTicker_name()+ "\0", print_writers);
						
						break;
					}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET " + logoPath + inning.getBatting_team().getTeamBadge() + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					break;
				}
				
				switch (whatToProcess.split(",")[3].toUpperCase()) {
				case "SCORE":
					switch (config.getBroadcaster()) {
					case Constants.ILT20:
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$select_Language"
								+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "THIS MATCH", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$English$txt_Header"
								+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
							+ battingCard.getRuns() + (battingCard.getStatus().equalsIgnoreCase(CricketUtil.NOT_OUT)?"*":"") + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " 
							+ battingCard.getBalls() + "\0", print_writers);
						break;
					default:
						switch (config.getBroadcaster()) {
						case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "THIS MATCH", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$English$StatHead1*GEOM*TEXT SET ", 
									config, Constants.TG20, print_writers, foreignLanguageData);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET THIS MATCH\0", print_writers);
							break;
						}
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Seperator*ACTIVE SET 1\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Score*GEOM*TEXT SET " + battingCard.getRuns() 
								+ (battingCard.getStatus().equalsIgnoreCase(CricketUtil.NOT_OUT)?"*":"") + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls*GEOM*TEXT SET " + battingCard.getBalls() + "\0", print_writers);
						break;
					}
					
					
					break;
				case "STRIKERATE":
					switch (config.getBroadcaster()) {
					case Constants.ILT20:
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$select_Language"
								+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "STRIKE RATE", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$English$txt_Header"
								+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + 
							"$Score*GEOM*TEXT SET \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide 
							+ "$Balls*GEOM*TEXT SET " + CricketFunctions.generateStrikeRate(battingCard.getRuns(), battingCard.getBalls(), 1) + "\0", print_writers);
						break;
					default:
						switch (config.getBroadcaster()) {
						case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "STRIKE RATE", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$English$StatHead1*GEOM*TEXT SET ", 
									config, Constants.TG20, print_writers, foreignLanguageData);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET STRIKE RATE \0", print_writers);
							break;
						}
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
								+ CricketFunctions.generateStrikeRate(battingCard.getRuns(), battingCard.getBalls(), 1) + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0", print_writers);				
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls*GEOM*TEXT SET \0", print_writers);
						break;
					}
					break;
				
				case "BOUNDARY":
					switch (config.getBroadcaster()) {
					case Constants.ILT20:
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$select_Language"
								+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "FOURS", "", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "/", "", null, 2,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "SIXES", "", null, 3,foreignLanguageDataList);
						
						foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$English$txt_Header"
								+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + 
								"$Score*GEOM*TEXT SET \0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide 
								+ "$Balls*GEOM*TEXT SET " + battingCard.getFours() + "/" + battingCard.getSixes() + "\0", print_writers);
						break;
					default:
						switch (config.getBroadcaster()) {
						case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "FOURS", "", null, 1,foreignLanguageDataList);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "/", "", null, 2,foreignLanguageDataList);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "SIXES", "", null, 3,foreignLanguageDataList);
							
							foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$English$StatHead1*GEOM*TEXT SET ", 
									config, Constants.TG20, print_writers, foreignLanguageData);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET FOURS/SIXES \0", print_writers);
							break;
						}
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
								+ battingCard.getFours() + "/" + battingCard.getSixes() + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls*GEOM*TEXT SET \0", print_writers);
						break;
					}
					break;
					
				case "BOUNDARY_PERCENT":
				    int fours = battingCard.getFours();
				    int sixes = battingCard.getSixes();
				    int totalRuns = battingCard.getRuns();
				    int boundaryRuns = (fours * 4) + (sixes * 6);
				    double boundaryPercent = 0;
				    if (totalRuns > 0) {
				        boundaryPercent = (boundaryRuns * 100.0) / totalRuns;
				    }
				   
				    switch (config.getBroadcaster()) {
				    case Constants.ILT20:
				    	CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$select_Language"
								+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "BOUNDARY", "", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "%", "", null, 2,foreignLanguageDataList);
						
						foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$English$txt_Header"
								+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
			
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + 
								"$Score*GEOM*TEXT SET \0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide 
								+ "$Balls*GEOM*TEXT SET " + String.format("%.0f", boundaryPercent) + "\0", print_writers);
				    	break;
				    	
			    	default:
			    		switch (config.getBroadcaster()) {
			    		case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "BOUNDARY", "", null, 1,foreignLanguageDataList);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "%", "", null, 2,foreignLanguageDataList);
							
							foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$English$StatHead1*GEOM*TEXT SET ", 
									config, Constants.TG20, print_writers, foreignLanguageData);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET FOURS/SIXES \0", print_writers);
							break;
			    		}
			    		CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
								+ String.format("%.0f", boundaryPercent) + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls*GEOM*TEXT SET \0", print_writers);
			    		break;
					}
				    break;
				}
				
				break;
			case "Control_Shift_V_change_on":
				
				switch (config.getBroadcaster()) {
				case Constants.ILT20:
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$Header$select_Language*FUNCTION*Omo*vis_con SET ", 
							config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, bowlingCard.getPlayer().getTicker_name(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$Header$English$txt_Header*GEOM*TEXT SET ", 
							config, Constants.ILT20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$img_Text1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_TEXT1 + inning.getBowling_team().getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Base$img_Base1*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE1 + inning.getBowling_team().getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Base$img_Base2*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE2 + inning.getBowling_team().getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Base$img_Base3*TEXTURE*IMAGE SET " 
							+ Constants.ILT20_BASE3 + inning.getBowling_team().getTeamBadge() + "\0", print_writers);
					break;
					
				default:
					switch (config.getBroadcaster()) {
					case Constants.TG20: case Constants.APLT20:
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Text$select_Language*FUNCTION*Omo*vis_con SET ", 
								config, Constants.TG20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, bowlingCard.getPlayer().getTicker_name(), 
								"", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Text$English$txt_Header*GEOM*TEXT SET ", 
								config, Constants.TG20, print_writers, foreignLanguageData);
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Base*TEXTURE*IMAGE SET " + base1Path + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$Text*TEXTURE*IMAGE SET " + text1Path  + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$Side" + WhichSide + "$Sub_Header$Text*TEXTURE*IMAGE SET " + text1Path 
								+ inning.getBowling_team().getTeamBadge() +"\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$base$Side" + WhichSide + "$ScoreGrp$Text*TEXTURE*IMAGE SET " + text1Path 
								+ inning.getBowling_team().getTeamBadge() +"\0", print_writers);

						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$img_Base2*TEXTURE*IMAGE SET IMAGE*/Default/Essentials/Textures/Color01\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$band$txt_Header*GEOM*TEXT SET " + battingCard.getPlayer().getTicker_name()+ "\0", print_writers);
						
						break;
					}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Badges*TEXTURE*IMAGE SET " + logoPath + inning.getBowling_team().getTeamBadge() + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Base01*TEXTURE*IMAGE SET " + base1Path + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Badge$img_Base02*TEXTURE*IMAGE SET " + base2Path  + inning.getBowling_team().getTeamBadge() +"\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$Select*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					break;
				}
				
				
				
				switch (whatToProcess.split(",")[3].toUpperCase()) {
				case "FIGURE":
					switch (config.getBroadcaster()) {
					case Constants.ILT20:
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$select_Language"
								+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "THIS MATCH", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$English$txt_Header"
								+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
								+ bowlingCard.getWickets() +"-"+ bowlingCard.getRuns() + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " 
								+ CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + "\0", print_writers);
						break;
					default:
						switch (config.getBroadcaster()) {
						case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "THIS MATCH", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$English$StatHead1*GEOM*TEXT SET ", 
									config, Constants.TG20, print_writers, foreignLanguageData);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET THIS MATCH\0", print_writers);
							break;
						}
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Seperator*ACTIVE SET 1\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Score"
								+ "*GEOM*TEXT SET " + bowlingCard.getWickets() +"-"+ bowlingCard.getRuns() + "\0", print_writers);
						
						switch (config.getBroadcaster()) {
						case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls"
									+ "*GEOM*TEXT SET " + CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + "\0", print_writers);
							break;
						case Constants.TRI_SERIES:  case Constants.MT20:
							if(bowlingCard.getOvers() == 0 && bowlingCard.getBalls() >= 0) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls"
										+ "*GEOM*TEXT SET " + CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + 
										" OVERS" + "\0", print_writers);
							}else if(bowlingCard.getOvers() == 1 && bowlingCard.getBalls() == 0) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls"
										+ "*GEOM*TEXT SET " + CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + 
										" OVER" + "\0", print_writers);
							}else if(bowlingCard.getOvers() == 1 && bowlingCard.getBalls() > 0) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls"
										+ "*GEOM*TEXT SET " + CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + 
										" OVERS" + "\0", print_writers);
							}else {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls"
										+ "*GEOM*TEXT SET " + CricketFunctions.OverBalls(bowlingCard.getOvers(), bowlingCard.getBalls()) + 
										" OVERS" + "\0", print_writers);
							}
							break;
						}
						break;
					}
					break;

				case "ECONOMY":
					switch (config.getBroadcaster()) {
					case Constants.ILT20:
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$select_Language"
								+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "ECONOMY", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$English$txt_Header"
								+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
								+ "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " 
								+ bowlingCard.getEconomyRate() + "\0", print_writers);
						break;
					default:
						switch (config.getBroadcaster()) {
						case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "TECONOMY", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$English$StatHead1*GEOM*TEXT SET ", 
									config, Constants.TG20, print_writers, foreignLanguageData);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$StatHead1"
									+ "*GEOM*TEXT SET ECONOMY \0", print_writers);
							break;
						}
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Score"
								+ "*GEOM*TEXT SET " + bowlingCard.getEconomyRate() + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls"
								+ "*GEOM*TEXT SET \0", print_writers);
						break;
					}
					
					
					break;
					
				case "DOT_PERCENT":
				    String[] Count = CricketFunctions.getScoreTypeData(CricketUtil.BOWLER, matchAllData, inning.getInningNumber(),
				            bowlingCard.getPlayerId(),"-",matchAllData.getEventFile().getEvents()).split("-");
				    int dotBalls = Integer.parseInt(Count[0]);
				    int totalBallsBowled = (bowlingCard.getOvers() * 6) + bowlingCard.getBalls();
				    double dotPercent = 0;
				    if (totalBallsBowled > 0) {
				        dotPercent = (dotBalls * 100.0) / totalBallsBowled;
				    }
				    
				    switch (config.getBroadcaster()) {
				    case Constants.ILT20:
				    	CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$select_Language"
								+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					    foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "DOT BALL", "", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "%", "", null, 2,foreignLanguageDataList);
						
						foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$SubHeader$Side" + WhichSide + "$English$txt_Header"
								+ "*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
								+ "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUp$Main$Data$ScoreGrp$Side" + WhichSide + "$Balls*GEOM*TEXT SET " 
								+ String.format("%.0f", dotPercent) + "\0", print_writers);
				    	break;
				    default:
				    	switch (config.getBroadcaster()) {
				    	case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$select_Language"
									+ "*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "DOT BALL", "", null, 1,foreignLanguageDataList);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "%", "", null, 2,foreignLanguageDataList);
							
							foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Sub_Header$English$StatHead1*GEOM*TEXT SET ", 
									config, Constants.TG20, print_writers, foreignLanguageData);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$StatHead1*GEOM*TEXT SET DOT BALL %\0", print_writers);
							break;
				    	}
				    	 CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Score*GEOM*TEXT SET " 
									+ String.format("%.0f", dotPercent) + "\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Seperator*ACTIVE SET 0\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$PopUps$POP_UP$Side" + WhichSide + "$Balls*GEOM*TEXT SET \0", print_writers);
				    	break;
					
					}
				    break;
				}
				break;
			}
			break;	
		}
		
		return status;
	}	
	public String populateMiniBody(int WhichSide, String whatToProcess, MatchAllData matchAllData, int WhichInning) throws StreamReadException, DatabindException, FileNotFoundException, IOException, InterruptedException {
		switch (config.getBroadcaster().toUpperCase()) {
		case Constants.ILT20:
			switch(whatToProcess) {
			case "Shift_F1":
				int battingSize=0;
				cont_name = "";
				omo_num = 0;
				rowId = 0;
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$HeaderBase$img_Base3*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE3 + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$HeaderBase$img_Base2*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE2 + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Header$img_Text3*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_TEXT3 + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$DataBase$img_Base1*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE1 + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$DataBase$img_Base2*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE2 + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$DataBase$img_Base3*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE3 + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
				
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Header$"
						+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata, inning.getBatting_team().getTeamName1(), 
						"", null, 0, foreignLanguageDataList);
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Header$select_Language$English$"
						+ "txt_Header*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
				
				//body shiftf1
				
				Collections.sort(inning.getBattingCard());
				for (BattingCard bc : inning.getBattingCard()) {			
					rowId = rowId + 1;
					switch (bc.getStatus().toUpperCase()) {
						case CricketUtil.OUT:
							omo_num = 0;
							cont_name = "$Dehighlight";
							battingSize = battingSize + 1;
							break;
						case CricketUtil.NOT_OUT:
							omo_num = 1;
							cont_name = "$Highlight";
							battingSize = battingSize + 1;
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId + 
									"$Highlight$img_Base2*TEXTURE*IMAGE SET " + Constants.ILT20_BASE2 + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
							break;
						case CricketUtil.STILL_TO_BAT:
							if(bc.getHowOut() != null) {
								if(bc.getHowOut().equalsIgnoreCase(CricketUtil.RETIRED_HURT) || 
										bc.getHowOut().equalsIgnoreCase(CricketUtil.CONCUSSED)) {
									omo_num = 0;
									cont_name = "$Dehighlight";
									battingSize = battingSize + 1;
								}
							}
							break;	
						}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber"
							+ "*FUNCTION*Omo*vis_con SET " + battingSize + " \0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$select_BatDataType*FUNCTION*Omo*vis_con SET " + omo_num + "\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$select_BatDataType" +cont_name + "$img_Text1$English$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$select_BatDataType" +cont_name + "$img_Text1$Hindi$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					String impactType = CricketFunctions.checkBatAndBallImpactInOutPlayer(matchAllData.getEventFile().getEvents(), bc.getPlayerId());
					if (!impactType.isEmpty()) {
						switch(impactType) {
						case "IMP_IN": //case "CON_IN":
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
									+ "$select_BatDataType" +cont_name + "$img_Text1$English$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 1\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
									+ "$select_BatDataType" +cont_name + "$img_Text1$Hindi$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 1\0", print_writers);
							break;
						case "IMP_OUT": //case "CON_OUT":
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
									+ "$select_BatDataType" +cont_name + "$img_Text1$English$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 2\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
									+ "$select_BatDataType" +cont_name + "$img_Text1$Hindi$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 2\0", print_writers);
							break;
						}
					}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId 
							+ "$BatDataGrp$img_Base2*TEXTURE*IMAGE SET " + Constants.ILT20_BASE1 + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
					
					if(omo_num == 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId + cont_name +
								"$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT1 + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
					}else {
						if(!inning.getBatting_team().getTeamBadge().equalsIgnoreCase("SW") && !inning.getBatting_team().getTeamBadge().equalsIgnoreCase("GG")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId + cont_name +
									"$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT1 + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId + cont_name +
									"$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT2 + "SW" + " \0", print_writers);
						}
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$FlagGrp*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$FlagGrp$img-Flag*TEXTURE*IMAGE SET " + Constants.ILT20_FLAG + bc.getPlayer().getNationality() + "\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId + cont_name + 
							"$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, bc.getPlayer().getTicker_name(), 
							"", null, 0, foreignLanguageDataList);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$select_BatDataType" +cont_name + "$img_Text1$English$txt_BatterName*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					String Out_not = "";
					if(bc.getStatus().toUpperCase().equalsIgnoreCase(CricketUtil.NOT_OUT)) {
						
						Out_not = "*";
					}else if(bc.getStatus().toUpperCase().equalsIgnoreCase(CricketUtil.OUT) || 
							bc.getStatus().toUpperCase().equalsIgnoreCase(CricketUtil.STILL_TO_BAT)) {
						
						Out_not = "";
						if(bc.getHowOut() != null) {
							if(bc.getHowOut().equalsIgnoreCase(CricketUtil.RETIRED_HURT)) {
								Out_not = "";
							}
						}
					}
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,   String.valueOf(bc.getRuns()), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$select_BatDataType" +cont_name + "$img_Text1$English$txt_Runs*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,  Out_not, 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$select_BatDataType" +cont_name + "$img_Text1$English$txt_NotOutStar*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,   String.valueOf( bc.getBalls()), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$select_BatDataType" +cont_name + "$img_Text1$English$txt_Balls*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
				}
				break;
			
			case "Shift_F2":
				int bowling_size=0;
				cont_name = "";
				omo_num = 0;
				rowId = 0;
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$HeaderBase$img_Base3*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE3 + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$HeaderBase$img_Base2*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE2 + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Header$img_Text3*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_TEXT3 + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$DataBase$img_Base1*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE1 + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$DataBase$img_Base2*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE2 + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$DataBase$img_Base3*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE3 + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
				
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Header$"
						+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata, inning.getBowling_team().getTeamName1(), 
						"", null, 0, foreignLanguageDataList);
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Header$select_Language$English$"
						+ "txt_Header*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
				
				//body shiftf1
				
				for (BowlingCard boc : inning.getBowlingCard()) {
					if(boc.getRuns() > 0 || ((boc.getOvers()*6)+boc.getBalls()) > 0) {
						rowId = rowId + 1;
						bowling_size=bowling_size + 1;
					}
					
					if(inning.getInningStatus().equalsIgnoreCase(CricketUtil.PAUSE)) {
						omo_num = 0;
						cont_name = "$Dehighlight";
					}else {
						switch (boc.getStatus().toUpperCase()) {
						case (CricketUtil.OTHER + CricketUtil.BOWLER):
							omo_num = 0;
							cont_name = "$Dehighlight";
							break;
						case (CricketUtil.LAST + CricketUtil.BOWLER):
							omo_num = 0;
							cont_name = "$Dehighlight";
							break;
						case (CricketUtil.CURRENT + CricketUtil.BOWLER):
							omo_num = 1;
							cont_name = "$Highlight";
							break;
						}
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber"
							+ "*FUNCTION*Omo*vis_con SET " + bowling_size + " \0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$select_BatDataType" +cont_name + "$img_Text1$English$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$select_BatDataType" +cont_name + "$img_Text1$Hindi$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_"+rowId+"$select_BatDataType"
							+ "*FUNCTION*Omo*vis_con SET " + String.valueOf(omo_num) + " \0", print_writers);
					
					String impactType = CricketFunctions.checkBatAndBallImpactInOutPlayer(matchAllData.getEventFile().getEvents(), boc.getPlayerId());
					if (!impactType.isEmpty()) {
						switch(impactType) {
						case "IMP_IN": //case "CON_IN":
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
									+ "$select_BatDataType" +cont_name + "$img_Text1$English$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 1\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
									+ "$select_BatDataType" +cont_name + "$img_Text1$Hindi$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 1\0", print_writers);
							break;
						case "IMP_OUT": //case "CON_OUT":
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
									+ "$select_BatDataType" +cont_name + "$img_Text1$English$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 2\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
									+ "$select_BatDataType" +cont_name + "$img_Text1$Hindi$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 2\0", print_writers);
							break;
						}
					}
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, String.valueOf(boc.getWickets() + "-" + boc.getRuns()), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$select_BatDataType" +cont_name + "$img_Text1$English$txt_Runs*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,  "", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$select_BatDataType" +cont_name + "$img_Text1$English$txt_NotOutStar*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, String.valueOf(CricketFunctions.OverBalls(boc.getOvers(),boc.getBalls())), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$select_BatDataType" +cont_name + "$img_Text1$English$txt_Balls*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId 
							+ "$BatDataGrp$img_Base2*TEXTURE*IMAGE SET " + Constants.ILT20_BASE1 + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
					
					if(omo_num == 0) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId +cont_name
								+ "$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT1 + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
					}else {
						if(!inning.getBowling_team().getTeamBadge().equalsIgnoreCase("SW") && !inning.getBowling_team().getTeamBadge().equalsIgnoreCase("GG")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId +cont_name
									+ "$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT1 + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId +cont_name
									+ "$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT2 + "SW" + " \0", print_writers);
						}
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId 
							+ "$Highlight$img_Base2*TEXTURE*IMAGE SET " + Constants.ILT20_BASE2 + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$FlagGrp*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$FlagGrp$img-Flag*TEXTURE*IMAGE SET " + Constants.ILT20_FLAG + boc.getPlayer().getNationality() + "\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId + cont_name + 
							"$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, boc.getPlayer().getTicker_name(), 
							"", null, 0, foreignLanguageDataList);
										
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + rowId  
							+ "$select_BatDataType" +cont_name + "$img_Text1$English$txt_BatterName*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
				}
			
				break;
			case "Alt_F7":
				
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Header$select_Language*FUNCTION*Omo*vis_con SET ", 
						config, Constants.ILT20, print_writers, foreignLanguageOmo);
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "STANDINGS", "", null, 0, foreignLanguageDataList);
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Header$select_Language$English$txt_Header*GEOM*TEXT SET ", 
						config, Constants.ILT20, print_writers, foreignLanguageData);
				
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_1$MiniPointsAll$Dehighlight$select_Language"
						+ "*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "P", "", null, 0, foreignLanguageDataList);
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_1$MiniPointsAll$Dehighlight$English$Stats_Grp"
						+ "$txt_Text1*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
				
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "W", "", null, 0, foreignLanguageDataList);
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_1$MiniPointsAll$Dehighlight$English$Stats_Grp"
						+ "$txt_Text2*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
				
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "L", "", null, 0, foreignLanguageDataList);
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_1$MiniPointsAll$Dehighlight$English$Stats_Grp"
						+ "$txt_Text3*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
				
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "PTS", "", null, 0, foreignLanguageDataList);
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_1$MiniPointsAll$Dehighlight$English$Stats_Grp"
						+ "$txt_Text4*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
				
				rowId = 1;
				for(int i=0; i<=leagueTable.getLeagueTeams().size()-1;i++) {
					rowId++;
					
					if(matchAllData.getSetup().getHomeTeam().getTeamName4().equalsIgnoreCase(leagueTable.getLeagueTeams().get(i).getTeamName())  
							|| matchAllData.getSetup().getAwayTeam().getTeamName4().equalsIgnoreCase(leagueTable.getLeagueTeams().get(i).getTeamName())) {
						omo = 1;
						containerName = "$Highlight";
					}else {
						omo = 0;
						containerName = "$Dehighlight";
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_" + rowId + "$MiniPointsAll$select_BatDataType"
							+ "*FUNCTION*Omo*vis_con SET " + omo + "\0", print_writers);
					
					if(leagueTable.getLeagueTeams().get(i).getQualifiedStatus().toUpperCase().trim().equalsIgnoreCase("Q")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_" + rowId + "$MiniPointsAll" + containerName
								+ "$English$Qualify$Select_Qualify*FUNCTION*Omo*vis_con SET 1\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_" + rowId + "$MiniPointsAll" + containerName
								+ "$Hindi$Qualify$Select_Qualify*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_" + rowId + "$MiniPointsAll" + containerName
								+ "$English$Qualify$Select_Qualify*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_" + rowId + "$MiniPointsAll" + containerName
								+ "$Hindi$Qualify$Select_Qualify*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					}
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_" + rowId + "$MiniPointsAll" + containerName 
							+ "$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, String.valueOf(i+1), "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_" + rowId + "$MiniPointsAll" + containerName 
							+ "$English$txt_Rank*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					for(Team team : Teams) {
						if(team.getTeamName4().equalsIgnoreCase(leagueTable.getLeagueTeams().get(i).getTeamName())) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_" + rowId + "$MiniPointsAll$img_Base2"
									+ "*TEXTURE*IMAGE SET " + Constants.ILT20_BASE2 + "EVENT" + "\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_" + rowId + "$MiniPointsAll" + containerName 
									+ "$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT1 + team.getTeamBadge() + "\0", print_writers);
							if(omo == 1) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_" + rowId + "$MiniPointsAll" + containerName 
										+ "$img_Base2*TEXTURE*IMAGE SET " + Constants.ILT20_BASE2 + team.getTeamBadge() + "\0", print_writers);
							}

							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata, team.getTeamName1(), "", 
									null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_" + rowId + "$MiniPointsAll" + containerName 
									+ "$English$txt_Name*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							break;
						}
					}
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, String.valueOf(leagueTable.getLeagueTeams().get(i).getPlayed()), "", 
							null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_" + rowId + "$MiniPointsAll" + containerName 
							+ "$English$Stats_Grp$txt_Text1*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, String.valueOf(leagueTable.getLeagueTeams().get(i).getWon()), "", 
							null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_" + rowId + "$MiniPointsAll" + containerName 
							+ "$English$Stats_Grp$txt_Text2*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, String.valueOf(leagueTable.getLeagueTeams().get(i).getLost()), "", 
							null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_" + rowId + "$MiniPointsAll" + containerName 
							+ "$English$Stats_Grp$txt_Text3*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, String.valueOf(leagueTable.getLeagueTeams().get(i).getPoints()), "", 
							null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Mini_Pointstable$MiniOut$Data$BatRow_" + rowId + "$MiniPointsAll" + containerName 
							+ "$English$Stats_Grp$txt_Text4*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
				}
				break;
			case "Alt_F1":
				int omo_num = 0, row_id = 0;
				boolean playerFound = false;
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$HeaderBase$img_Base3*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE3 + team.getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$HeaderBase$img_Base2*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE2 + team.getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Header$img_Text3*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_TEXT3 + team.getTeamBadge() + " \0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$DataBase$img_Base1*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE1 + team.getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$DataBase$img_Base2*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE2 + team.getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$DataBase$img_Base3*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE3 + team.getTeamBadge() + " \0", print_writers);
				
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Header$"
						+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, player.getTicker_name(), 
						"", null, 0, foreignLanguageDataList);
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Header$select_Language$English$"
						+ "txt_Header*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
			
				processedMatches = new HashSet<>();
				playerMatchData = new HashMap<>();

				// FIRST PASS
				for(HeadToHeadPlayer h2h : headToHead) {
					if(h2h.getTeam() == null || h2h.getOpponentTeam() == null)
						continue;
					if(!h2h.getTeam().getTeamName4().equalsIgnoreCase(team.getTeamName4()))
						continue;
					String matchName = h2h.getMatchFileName();

					// STORE PLAYER DATA
					if(h2h.getPlayerId() == player.getPlayerId()) {
						playerMatchData.put(matchName, h2h);
					}
				}

				// SECOND PASS
				for(HeadToHeadPlayer h2h : headToHead) {
					if(h2h.getTeam() == null || h2h.getOpponentTeam() == null)
						continue;
					if(!h2h.getTeam().getTeamName4().equalsIgnoreCase(team.getTeamName4()))
						continue;
					String matchName = h2h.getMatchFileName();

					// AVOID DUPLICATE MATCH ROWS
					if(processedMatches.contains(matchName))
						continue;
					processedMatches.add(matchName);
					row_id++;
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber"
							+ "*FUNCTION*Omo*vis_con SET " + row_id + " \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
							+ "$select_BatDataType*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
							+ "$select_BatDataType$Dehighlight$img_Text1$English$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
							+ "$select_BatDataType$Dehighlight$img_Text1$Hindi$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id 
							+ "$BatDataGrp$img_Base2*TEXTURE*IMAGE SET " + Constants.ILT20_BASE1 + team.getTeamBadge() + " \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id 
							+ "$Dehighlight$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT1 + team.getTeamBadge() + " \0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
							+ "$FlagGrp*ACTIVE SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id + 
							"$Dehighlight$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,"v",
						    "", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata,
							h2h.getOpponentTeam().getTeamName1().trim().toUpperCase(),"", null, 2,foreignLanguageDataList);
					if(h2h.getMatchFileName().contains("ELIMINATOR")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", ELM","", null, 3,foreignLanguageDataList);
					}else if(h2h.getMatchFileName().contains("QUALIFIER 1")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", QF 1","", null, 3,foreignLanguageDataList);
					}else if(h2h.getMatchFileName().contains("QUALIFIER 2")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", QF 2","", null, 3,foreignLanguageDataList);
					}else if(h2h.getMatchFileName().contains("SEMI-FINAL 1")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", SF 1","", null, 3,foreignLanguageDataList);
					}else if(h2h.getMatchFileName().contains("SEMI-FINAL 2")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", SF 2","", null, 3,foreignLanguageDataList);
					}else if(h2h.getMatchFileName().contains("FINAL")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", FINAL","", null, 3,foreignLanguageDataList);
					}else {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", " + getMatchCode(h2h.getMatchFileName().replace(".json", "")),"", null, 3,foreignLanguageDataList);
					}

					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
							+ "$Dehighlight$img_Text1$English$txt_BatterName*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);

					// PLAYER PLAYED
					if(playerMatchData.containsKey(matchName)) {
						HeadToHeadPlayer ply = playerMatchData.get(matchName);
						
						if(ply.getInningStarted().contains("Y")) {
							// NOT OUT
							if(ply.getDismissed().contains("N")) {
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,  "*", "", null, 0, foreignLanguageDataList);
							}else if(ply.getDismissed().contains("Y")) {
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,  "", "", null, 0, foreignLanguageDataList);
							}
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
									+ "$Dehighlight$img_Text1$English$txt_NotOutStar*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,   String.valueOf(ply.getRuns()), 
									"", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
									+ "$Dehighlight$img_Text1$English$txt_Runs*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,   String.valueOf( ply.getBallsFaced()), 
									"", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
									+ "$Dehighlight$img_Text1$English$txt_Balls*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						}else {
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,  "", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
									+ "$Dehighlight$img_Text1$English$txt_NotOutStar*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "DNB", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
									+ "$Dehighlight$img_Text1$English$txt_Runs*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
									+ "$Dehighlight$img_Text1$English$txt_Balls*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						}
					}
					// PLAYER DID NOT PLAY
					else {
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,  "", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
								+ "$Dehighlight$img_Text1$English$txt_NotOutStar*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "DNP", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
								+ "$Dehighlight$img_Text1$English$txt_Runs*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
								+ "$Dehighlight$img_Text1$English$txt_Balls*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					}
				}
				
				for(BattingCard bc : inning.getBattingCard()) {
					if(bc.getPlayerId() == player.getPlayerId()) {
						row_id++;
						playerFound = true;
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber"
								+ "*FUNCTION*Omo*vis_con SET " + row_id + " \0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
								+ "$select_BatDataType*FUNCTION*Omo*vis_con SET 1\0", print_writers);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
								+ "$select_BatDataType$Highlight$img_Text1$English$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
								+ "$select_BatDataType$Highlight$img_Text1$Hindi$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id 
								+ "$BatDataGrp$img_Base2*TEXTURE*IMAGE SET " + Constants.ILT20_BASE1 + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id 
								+ "$Highlight$img_Base2*TEXTURE*IMAGE SET " + Constants.ILT20_BASE2 + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
						
						if(!inning.getBatting_team().getTeamBadge().equalsIgnoreCase("SW") && !inning.getBatting_team().getTeamBadge().equalsIgnoreCase("GG")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id 
									+ "$Highlight$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT1 + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id 
									+ "$Highlight$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT2 + "SW" + " \0", print_writers);
						}
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
								+ "$FlagGrp*ACTIVE SET 0\0", print_writers);
						
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id + 
								"$Highlight$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
						
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,"v",
							    "", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata,
								inning.getBowling_team().getTeamName1().trim().toUpperCase(),"", null, 2,foreignLanguageDataList);
						
						if(matchAllData.getSetup().getMatchIdent().contains("ELIMINATOR")) {
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
									", ELM","", null, 3,foreignLanguageDataList);
						}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 1")) {
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
									", QF 1","", null, 3,foreignLanguageDataList);
						}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 2")) {
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
									", QF 2","", null, 3,foreignLanguageDataList);
						}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 1")) {
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
									", SF 1","", null, 3,foreignLanguageDataList);
						}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 2")) {
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
									", SF 2","", null, 3,foreignLanguageDataList);
						}else if(matchAllData.getSetup().getMatchIdent().contains("FINAL")) {
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
									", FINAL","", null, 3,foreignLanguageDataList);
						}else {
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
									", " + getMatchCode(matchAllData.getSetup().getMatchIdent()),"", null, 3,foreignLanguageDataList);
						}

						foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
						
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
								+ "$Highlight$img_Text1$English$txt_BatterName*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						if(bc.getStatus().equalsIgnoreCase(CricketUtil.STILL_TO_BAT)) {
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,  "", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
									+ "$Highlight$img_Text1$English$txt_NotOutStar*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "DNB", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
									+ "$Highlight$img_Text1$English$txt_Runs*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
									+ "$Highlight$img_Text1$English$txt_Balls*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
						}else {
							if(bc.getStatus().equalsIgnoreCase(CricketUtil.OUT)) {
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,  "", "", null, 0, foreignLanguageDataList);
							}else {
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,  "*", "", null, 0, foreignLanguageDataList);
							}
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
									+ "$Highlight$img_Text1$English$txt_NotOutStar*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,   String.valueOf(bc.getRuns()), 
									"", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
									+ "$Highlight$img_Text1$English$txt_Runs*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,   String.valueOf( bc.getBalls()), 
									"", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
									+ "$Highlight$img_Text1$English$txt_Balls*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);

						}
					}
				}
				if(!playerFound) {
					row_id++;

					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber"
							+ "*FUNCTION*Omo*vis_con SET " + row_id + " \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
							+ "$select_BatDataType*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
							+ "$select_BatDataType$Highlight$img_Text1$English$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
							+ "$select_BatDataType$Highlight$img_Text1$Hindi$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id 
							+ "$BatDataGrp$img_Base2*TEXTURE*IMAGE SET " + Constants.ILT20_BASE1 + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id 
							+ "$Highlight$img_Base2*TEXTURE*IMAGE SET " + Constants.ILT20_BASE2 + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
					
					if(!inning.getBatting_team().getTeamBadge().equalsIgnoreCase("SW") && !inning.getBatting_team().getTeamBadge().equalsIgnoreCase("GG")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id 
								+ "$Highlight$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT1 + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id 
								+ "$Highlight$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT2 + "SW" + " \0", print_writers);
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
							+ "$FlagGrp*ACTIVE SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id + 
							"$Highlight$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,"v",
						    "", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata,
							inning.getBowling_team().getTeamName1().trim().toUpperCase(),"", null, 2,foreignLanguageDataList);
					
					if(matchAllData.getSetup().getMatchIdent().contains("ELIMINATOR")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", ELM","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 1")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", QF 1","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 2")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", QF 2","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 1")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", SF 1","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 2")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", SF 2","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("FINAL")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", FINAL","", null, 3,foreignLanguageDataList);
					}else {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", " + getMatchCode(matchAllData.getSetup().getMatchIdent()),"", null, 3,foreignLanguageDataList);
					}

					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
							+ "$Highlight$img_Text1$English$txt_BatterName*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,  "", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
							+ "$Highlight$img_Text1$English$txt_NotOutStar*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "DNP", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
							+ "$Highlight$img_Text1$English$txt_Runs*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_id  
							+ "$Highlight$img_Text1$English$txt_Balls*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
				}
				break;
				
			case "Alt_F2":
				int row_no = 0;
				String ident = "", grp = "";
				rowId = 0;
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$HeaderBase$img_Base3*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE3 + team.getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$HeaderBase$img_Base2*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE2 + team.getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Header$img_Text3*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_TEXT3 + team.getTeamBadge() + " \0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$DataBase$img_Base1*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE1 + team.getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$DataBase$img_Base2*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE2 + team.getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$DataBase$img_Base3*TEXTURE*IMAGE SET " 
						+ Constants.ILT20_BASE3 + team.getTeamBadge() + " \0", print_writers);
				
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Header$"
						+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, player.getTicker_name(), 
						"", null, 0, foreignLanguageDataList);
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Header$select_Language$English$"
						+ "txt_Header*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
				
				Map<String, java.util.List<HeadToHeadPlayer>> matchWiseH2H = new LinkedHashMap<>();
			    Map<String, List<HeadToHeadPlayer>> selectedPlayerH2H = new LinkedHashMap<>();
			    
			    for (HeadToHeadPlayer h2h : headToHead) {

			        if (h2h.getTeam() == null || h2h.getTeam().getTeamName4() == null) {
			            continue;
			        }

			        if (!h2h.getTeam().getTeamName4().equalsIgnoreCase(team.getTeamName4())) {
			            continue;
			        }

			        String matchFileName = h2h.getMatchFileName();

			        if (matchFileName == null || matchFileName.trim().isEmpty()) {
			            continue;
			        }

			        String matchKey = matchFileName.toUpperCase();

			        if (!matchWiseH2H.containsKey(matchKey)) {
			            matchWiseH2H.put(matchKey, new java.util.ArrayList<HeadToHeadPlayer>());
			        }

			        matchWiseH2H.get(matchKey).add(h2h);

			        if (h2h.getPlayerId() == player.getPlayerId()) {
			            selectedPlayerH2H.computeIfAbsent(matchKey, k -> new ArrayList<>()).add(h2h);
			        }
			    }
				
			    for (Map.Entry<String, java.util.List<HeadToHeadPlayer>> entry : matchWiseH2H.entrySet()) {
			    	String matchKey = entry.getKey();
			    	java.util.List<HeadToHeadPlayer> matchRecords = entry.getValue();	
			        List<HeadToHeadPlayer> selectedRecords = selectedPlayerH2H.get(matchKey);
			        if (selectedRecords != null && !selectedRecords.isEmpty()) {
			        	for (HeadToHeadPlayer h2h : selectedRecords) {
			        		row_no++;
			                
			                String MatchName = h2h.getMatchFileName();
				            ident = "";
				            File setupFile = new File(CricketUtil.CRICKET_DIRECTORY + CricketUtil.SETUP_DIRECTORY + h2h.getMatchFileName());

				            if (setupFile.exists()) {
				                ident = new ObjectMapper().readValue(new InputStreamReader(new FileInputStream(setupFile),StandardCharsets.UTF_8),Setup.class).getMatchIdent();
				            }
				            
				            CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber"
									+ "*FUNCTION*Omo*vis_con SET " + row_no + " \0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
									+ "$select_BatDataType*FUNCTION*Omo*vis_con SET 0\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
									+ "$select_BatDataType$Dehighlight$img_Text1$English$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
									+ "$select_BatDataType$Dehighlight$img_Text1$Hindi$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no 
									+ "$BatDataGrp$img_Base2*TEXTURE*IMAGE SET " + Constants.ILT20_BASE1 + team.getTeamBadge() + " \0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no 
									+ "$Dehighlight$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT1 + team.getTeamBadge() + " \0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
									+ "$FlagGrp*ACTIVE SET 0\0", print_writers);
							
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no + 
									"$Dehighlight$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
							
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,"v",
								    "", null, 1,foreignLanguageDataList);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata,
									h2h.getOpponentTeam().getTeamName1().trim().toUpperCase(),"", null, 2,foreignLanguageDataList);
							if(h2h.getMatchFileName().contains("ELIMINATOR")) {
								foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
										", ELM","", null, 3,foreignLanguageDataList);
							}else if(h2h.getMatchFileName().contains("QUALIFIER 1")) {
								foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
										", QF 1","", null, 3,foreignLanguageDataList);
							}else if(h2h.getMatchFileName().contains("QUALIFIER 2")) {
								foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
										", QF 2","", null, 3,foreignLanguageDataList);
							}else if(h2h.getMatchFileName().contains("SEMI-FINAL 1")) {
								foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
										", SF 1","", null, 3,foreignLanguageDataList);
							}else if(h2h.getMatchFileName().contains("SEMI-FINAL 2")) {
								foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
										", SF 2","", null, 3,foreignLanguageDataList);
							}else if(h2h.getMatchFileName().contains("FINAL")) {
								foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
										", FINAL","", null, 3,foreignLanguageDataList);
							}else {
								foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
										", " + getMatchCode(h2h.getMatchFileName().replace(".json", "")),"", null, 3,foreignLanguageDataList);
							}

							foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
							
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
									+ "$Dehighlight$img_Text1$English$txt_BatterName*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
							if (h2h.getBallsBowled() == 0) {
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,  "", "", null, 0, foreignLanguageDataList);
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
										+ "$Dehighlight$img_Text1$English$txt_NotOutStar*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
								
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "DNB", "", null, 0, foreignLanguageDataList);
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
										+ "$Dehighlight$img_Text1$English$txt_Runs*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
								
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
										+ "$Dehighlight$img_Text1$English$txt_Balls*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
				            } else {
				            	foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,  "", "", null, 0, foreignLanguageDataList);
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
										+ "$Dehighlight$img_Text1$English$txt_NotOutStar*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
								
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, h2h.getWickets() + "-" + h2h.getRunsConceded(), 
										"", null, 0, foreignLanguageDataList);
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
										+ "$Dehighlight$img_Text1$English$txt_Runs*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
								
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, CricketFunctions.OverBalls(0, h2h.getBallsBowled()), 
										"", null, 0, foreignLanguageDataList);
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
										+ "$Dehighlight$img_Text1$English$txt_Balls*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
				            }
			        	}
			        }else {
			        	HeadToHeadPlayer matchReference = null;
			        	for (HeadToHeadPlayer temp : matchRecords) {
			                if (temp.getTeam() != null && temp.getTeam().getTeamName4() != null
			                        && temp.getTeam().getTeamName4().equalsIgnoreCase(team.getTeamName4())) {

			                    matchReference = temp;
			                    break;
			                }
			            }
			        	
			        	if (matchReference == null) {
			                continue;
			            }

			            row_no++;
			            ident = "";

			            File setupFile = new File(CricketUtil.CRICKET_DIRECTORY + CricketUtil.SETUP_DIRECTORY + matchReference.getMatchFileName());

			            if (setupFile.exists()) {
			                ident = new ObjectMapper().readValue(new InputStreamReader(new FileInputStream(setupFile),StandardCharsets.UTF_8),Setup.class).getMatchIdent();
			            }
			            
			            CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber"
								+ "*FUNCTION*Omo*vis_con SET " + row_no + " \0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
								+ "$select_BatDataType*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
								+ "$select_BatDataType$Dehighlight$img_Text1$English$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
								+ "$select_BatDataType$Dehighlight$img_Text1$Hindi$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no 
								+ "$BatDataGrp$img_Base2*TEXTURE*IMAGE SET " + Constants.ILT20_BASE1 + team.getTeamBadge() + " \0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no 
								+ "$Dehighlight$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT1 + team.getTeamBadge() + " \0", print_writers);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
								+ "$FlagGrp*ACTIVE SET 0\0", print_writers);
						
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no + 
								"$Dehighlight$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
						
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,"v",
							    "", null, 1,foreignLanguageDataList);
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata,
								matchReference.getOpponentTeam().getTeamName1().trim().toUpperCase(),"", null, 2,foreignLanguageDataList);
						if(matchReference.getMatchFileName().contains("ELIMINATOR")) {
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
									", ELM","", null, 3,foreignLanguageDataList);
						}else if(matchReference.getMatchFileName().contains("QUALIFIER 1")) {
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
									", QF 1","", null, 3,foreignLanguageDataList);
						}else if(matchReference.getMatchFileName().contains("QUALIFIER 2")) {
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
									", QF 2","", null, 3,foreignLanguageDataList);
						}else if(matchReference.getMatchFileName().contains("SEMI-FINAL 1")) {
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
									", SF 1","", null, 3,foreignLanguageDataList);
						}else if(matchReference.getMatchFileName().contains("SEMI-FINAL 2")) {
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
									", SF 2","", null, 3,foreignLanguageDataList);
						}else if(matchReference.getMatchFileName().contains("FINAL")) {
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
									", FINAL","", null, 3,foreignLanguageDataList);
						}else {
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
									", " + getMatchCode(matchReference.getMatchFileName().replace(".json", "")),"", null, 3,foreignLanguageDataList);
						}

						foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
						
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
								+ "$Dehighlight$img_Text1$English$txt_BatterName*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,  "", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
								+ "$Dehighlight$img_Text1$English$txt_NotOutStar*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "DNP", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
								+ "$Dehighlight$img_Text1$English$txt_Runs*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
						
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
								+ "$Dehighlight$img_Text1$English$txt_Balls*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
			        }
			    }
				
				boolean playerIsInBoc = false;
				if(inning.getBowlingCard() != null) {
					for(BowlingCard boc : inning.getBowlingCard()) {
						if(boc.getPlayerId() == player.getPlayerId()) {
							playerIsInBoc = true;
							row_no++;
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber"
									+ "*FUNCTION*Omo*vis_con SET " + row_no + " \0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
									+ "$select_BatDataType*FUNCTION*Omo*vis_con SET 1\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
									+ "$select_BatDataType$Highlight$img_Text1$English$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
									+ "$select_BatDataType$Highlight$img_Text1$Hindi$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no 
									+ "$BatDataGrp$img_Base2*TEXTURE*IMAGE SET " + Constants.ILT20_BASE1 + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no 
									+ "$Highlight$img_Base2*TEXTURE*IMAGE SET " + Constants.ILT20_BASE2 + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
							
							if(!inning.getBowling_team().getTeamBadge().equalsIgnoreCase("SW") && !inning.getBowling_team().getTeamBadge().equalsIgnoreCase("GG")) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no 
										+ "$Highlight$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT1 + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
							}else {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no 
										+ "$Highlight$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT2 + "SW" + " \0", print_writers);
							}
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
									+ "$FlagGrp*ACTIVE SET 0\0", print_writers);
							
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no + 
									"$Highlight$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
							
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,"v",
								    "", null, 1,foreignLanguageDataList);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata,
									inning.getBatting_team().getTeamName1().trim().toUpperCase(),"", null, 2,foreignLanguageDataList);
							
							if(matchAllData.getSetup().getMatchIdent().contains("ELIMINATOR")) {
								foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
										", ELM","", null, 3,foreignLanguageDataList);
							}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 1")) {
								foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
										", QF 1","", null, 3,foreignLanguageDataList);
							}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 2")) {
								foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
										", QF 2","", null, 3,foreignLanguageDataList);
							}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 1")) {
								foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
										", SF 1","", null, 3,foreignLanguageDataList);
							}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 2")) {
								foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
										", SF 2","", null, 3,foreignLanguageDataList);
							}else if(matchAllData.getSetup().getMatchIdent().contains("FINAL")) {
								foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
										", FINAL","", null, 3,foreignLanguageDataList);
							}else {
								foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
										", " + getMatchCode(matchAllData.getSetup().getMatchIdent()),"", null, 3,foreignLanguageDataList);
							}

							foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
							
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
									+ "$Highlight$img_Text1$English$txt_BatterName*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,  "", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
									+ "$Highlight$img_Text1$English$txt_NotOutStar*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, boc.getWickets()+"-"+ boc.getRuns(), 
									"", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
									+ "$Highlight$img_Text1$English$txt_Runs*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, CricketFunctions.OverBalls(boc.getOvers(), boc.getBalls()), 
									"", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
									+ "$Highlight$img_Text1$English$txt_Balls*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							break;
						}else {
							playerIsInBoc = false;
						}
					}
				}
				
				if(!playerIsInBoc) {
					row_no++;
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber"
							+ "*FUNCTION*Omo*vis_con SET " + row_no + " \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
							+ "$select_BatDataType*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
							+ "$select_BatDataType$Highlight$img_Text1$English$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
							+ "$select_BatDataType$Highlight$img_Text1$Hindi$Impact_Sub_Grp$Select_IMP_SUB*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no 
							+ "$BatDataGrp$img_Base2*TEXTURE*IMAGE SET " + Constants.ILT20_BASE1 + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no 
							+ "$Highlight$img_Base2*TEXTURE*IMAGE SET " + Constants.ILT20_BASE2 + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
					
					if(!inning.getBowling_team().getTeamBadge().equalsIgnoreCase("SW") && !inning.getBowling_team().getTeamBadge().equalsIgnoreCase("GG")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no 
								+ "$Highlight$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT1 + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no 
								+ "$Highlight$img_Text1*TEXTURE*IMAGE SET " + Constants.ILT20_TEXT2 + "SW" + " \0", print_writers);
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
							+ "$FlagGrp*ACTIVE SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no + 
							"$Highlight$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.ILT20, print_writers, foreignLanguageOmo);
					
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,"v",
						    "", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata,
							inning.getBatting_team().getTeamName1().trim().toUpperCase(),"", null, 2,foreignLanguageDataList);
					
					if(matchAllData.getSetup().getMatchIdent().contains("ELIMINATOR")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", ELM","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 1")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", QF 1","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 2")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", QF 2","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 1")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", SF 1","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 2")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", SF 2","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("FINAL")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", FINAL","", null, 3,foreignLanguageDataList);
					}else {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", " + getMatchCode(matchAllData.getSetup().getMatchIdent()),"", null, 3,foreignLanguageDataList);
					}

					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
							+ "$Highlight$img_Text1$English$txt_BatterName*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata,  "", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
							+ "$Highlight$img_Text1$English$txt_NotOutStar*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "DNP", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
							+ "$Highlight$img_Text1$English$txt_Runs*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
							+ "$Highlight$img_Text1$English$txt_Balls*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
					
					List<Player> plyrs = (matchAllData.getSetup().getHomeTeamId() == team.getTeamId() ? matchAllData.getSetup().getHomeSquad() : 
						matchAllData.getSetup().getAwaySquad());
					for(Player plyr : plyrs) {
						if(plyr.getPlayerId() == player.getPlayerId()) {
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "DNB", "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$MiniOut$Data$select_RowNumber$BatRow_" + row_no  
									+ "$Highlight$img_Text1$English$txt_Runs*GEOM*TEXT SET ", config, Constants.ILT20, print_writers, foreignLanguageData);
							break;
						}
					}
				}
				break;
			}
			break;
		case Constants.BAN_AFG_SERIES: case Constants.WCL: case Constants.ACC: case Constants.PAK_U19: case Constants.AFG_SERIES: case Constants.TEST_T20:
			switch (whatToProcess) {
			case "Control_Alt_F3":
				rowId = 0;
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 3 \0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.ACC: case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$PhaseScores$AllDataGrp$CardAll$Header$img_Logo*TEXTURE*IMAGE SET "
							+ Constants.ACC_FLAG + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$PhaseScores$AllDataGrp$CardAll$Header$TeamNameGrp$"
							+ "txt_LastName*GEOM*TEXT SET " + inning.getBatting_team().getTeamName1() + "\0",print_writers);
					break;
				}
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$PhaseScores$AllDataGrp$CardAll$Data$DataGrp"
						+ "*FUNCTION*Grid*num_row SET " + overWiseData.size() + " \0",print_writers);
				
				for (String overData : overWiseData) {
					rowId = rowId + 1;
					cont_name = "$Dehighlight";
					
					System.out.println(overData);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$PhaseScores$AllDataGrp$CardAll$Data$DataGrp$Row"
								+ rowId + "$RowAnimation$Select*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$PhaseScores$AllDataGrp$CardAll$Data$DataGrp$Row"
								+ rowId + "$RowAnimation$Select" + cont_name + "$txt_PlayerName*GEOM*TEXT SET " + "OVERS " + overData.split("_")[0] + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$PhaseScores$AllDataGrp$CardAll$Data$DataGrp$Row"
								+ rowId + "$RowAnimation$Select" + cont_name + "$txt_Data1*GEOM*TEXT SET " + (overData.split("_")[1].equalsIgnoreCase("0-0")
										? "-" : overData.split("_")[1]) + "\0",print_writers);
				}
				break;
			case "Alt_F7":
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 2\0", print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.ACC: case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Pointstable"
							+ "$AllDataGrp$CardAll$Header$img_Logo*TEXTURE*IMAGE SET " + Constants.ACC_FLAG + "TLogo_White" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Pointstable$Header$txt_LastName"
							+ "*GEOM*TEXT SET " + (WhichGroup.equalsIgnoreCase("GroupA") ? "GROUP A" : "GROUP B") + "\0", print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Pointstable"
							+ "$AllDataGrp$CardAll$Header$img_Logo*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + "EVENT_WHITE" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Pointstable$Header$txt_LastName"
							+ "*GEOM*TEXT SET \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Pointstable$Data$DataGrp"
							+ "*FUNCTION*Grid*num_row SET 4\0", print_writers);
					break;
				}
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Pointstable$Header$txt_FirstName"
						+ "*GEOM*TEXT SET POINTS TABLE\0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Pointstable$Data$Row1$Select"
						+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
				
				rowId = 1;
				for(int i=0; i<=leagueTable.getLeagueTeams().size()-1;i++) {
					rowId++;
					
					if(matchAllData.getSetup().getHomeTeam().getTeamBadge().equalsIgnoreCase(leagueTable.getLeagueTeams().get(i).getTeamName())  
							|| matchAllData.getSetup().getAwayTeam().getTeamBadge().equalsIgnoreCase(leagueTable.getLeagueTeams().get(i).getTeamName())) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Pointstable$Data$Row" + rowId + 
								"$Select*FUNCTION*Omo*vis_con SET 1\0", print_writers);
						containerName = "$Highlight";
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Pointstable$Data$Row" + rowId + 
								"$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						containerName = "$Dehighlight";
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Pointstable$Data$Row" + rowId + 
							containerName + "$txt_Pos*ACTIVE SET 1\0", print_writers);
					if(leagueTable.getLeagueTeams().get(i).getQualifiedStatus().trim().equalsIgnoreCase("")) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Pointstable$Data$Row" + rowId + 
								containerName + "$txt_Pos*GEOM*TEXT SET " + (rowId - 1) + "\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Pointstable$Data$Row" + rowId + 
								containerName + "$txt_Pos*GEOM*TEXT SET Q\0", print_writers);
					}
					
					for(Team team : Teams) {
						if(team.getTeamBadge().equalsIgnoreCase(leagueTable.getLeagueTeams().get(i).getTeamName())) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Pointstable$Data$Row" + rowId 
									+ containerName + "$txt_Name*ACTIVE SET 1\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Pointstable$Data$Row" + rowId 
									+ containerName + "$txt_Name*GEOM*TEXT SET " + team.getTeamName1() + "\0", print_writers);
						}
					}
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Pointstable$Data$Row" + rowId 
							+ containerName + "$txt_1*GEOM*TEXT SET " + leagueTable.getLeagueTeams().get(i).getPlayed() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Pointstable$Data$Row" + rowId 
							+ containerName + "$txt_2*GEOM*TEXT SET " + leagueTable.getLeagueTeams().get(i).getWon() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Pointstable$Data$Row" + rowId 
							+ containerName + "$txt_4*GEOM*TEXT SET " + leagueTable.getLeagueTeams().get(i).getNetRunRate() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Pointstable$Data$Row" + rowId 
							+ containerName + "$txt_3*GEOM*TEXT SET " + leagueTable.getLeagueTeams().get(i).getPoints() + "\0", print_writers);
					
				}
				break;
			case "Shift_F1":
				int row_ids = 0, omo_numb = 0, batting_size = 0;
				String cont_name = "",out_not = "";
				
//				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Main$Select*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.TEST_T20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$AllDesign$img_Base1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 + 
							IndexController.whichBase + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$AllDesign$img_Base2*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE2 + 
							IndexController.whichBase + "\0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$AllDataGrp$Header$img_Base1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 + 
							inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$AllDataGrp$Header$img_RightBase*TEXTURE*IMAGE SET " + Constants.TEST_T20_RIGHTBASE + 
							IndexController.whichBase + "\0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$AllDataGrp$Header$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_TEXT1 + 
							IndexController.whichBase + "\0",print_writers);
					
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "*FUNCTION*Omo*vis_con SET 1\0",print_writers);
					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
					break;
				}
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDataGrp$CardAll$Header$img_Logo*TEXTURE*IMAGE SET "
							+ Constants.BAN_AFG_SERIES_LOGO + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Header$TeamNameGrp$"
							+ "txt_FirstName*GEOM*TEXT SET " + "" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Header$TeamNameGrp$"
							+ "txt_LastName*GEOM*TEXT SET " + inning.getBatting_team().getTeamName3() + "\0",print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDesign$img_Base1*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_BASE1 + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDataGrp$CardAll$Header$img_Logo*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_FLAG + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDataGrp$CardAll$Header$TeamNameGrp$"
							+ "txt_LastName*GEOM*TEXT SET " + inning.getBatting_team().getTeamName1() + "\0",print_writers);
					break;
				case Constants.ACC: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDataGrp$CardAll$Header$img_Logo*TEXTURE*IMAGE SET "
							+ Constants.ACC_FLAG + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDataGrp$CardAll$Header$TeamNameGrp$"
							+ "txt_LastName*GEOM*TEXT SET " + inning.getBatting_team().getTeamName1() + "\0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Header$img_Logo"
							+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					switch(matchAllData.getSetup().getMatchType()) {
					case "TEST":
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Header$TeamNameGrp$"
								+ "txt_LastName*GEOM*TEXT SET " + inning.getBatting_team().getTeamName4() + (inning.getInningNumber() == 1 ? " - 1st INNS" : 
									inning.getInningNumber() == 2 ? " - 1st INNS" : " - 2nd INNS") + "\0",print_writers);
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Header$TeamNameGrp$"
								+ "txt_LastName*GEOM*TEXT SET " + inning.getBatting_team().getTeamName1() + "\0",print_writers);
						break;
					}
					break;
				case Constants.TEST_T20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$img_Flag*TEXTURE*IMAGE SET " 
							+ Constants.TEST_T20_BADGES + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$txt_FirstName*GEOM*TEXT SET " + 
							inning.getBatting_team().getTeamName4() + (inning.getInningNumber() == 1 ? " - 1st INNS" : 
								inning.getInningNumber() == 2 ? " - 1st INNS" : " - 2nd INNS") + " \0", print_writers);
					
					break;	
				}
				
//				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Header$TeamNameGrp$"
//						+ "txt_LastName*GEOM*TEXT SET " + inning.getBatting_team().getTeamName4() + (inning.getInningNumber() == 1 ? " - 1st INNS" : 
//							inning.getInningNumber() == 2 ? " - 1st INNS" : " - 2nd INNS") + "\0",print_writers);

//				CricketFunctions.DoadWriteCommandToAllViz(
//						"-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDesign$DataBaseAll$SummaryBaseScale$img_base1*TEXTURE*IMAGE SET "
//								+ Constants.BAN_AFG_SERIES_BASE1 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);
//				CricketFunctions.DoadWriteCommandToAllViz(
//						"-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDesign$DataBaseAll$SummaryBaseScale$img_base2*TEXTURE*IMAGE SET "
//								+ Constants.BAN_AFG_SERIES_BASE2 + inning.getBatting_team().getTeamBadge() + " \0",print_writers);

				Collections.sort(inning.getBattingCard());

				for (BattingCard bc : inning.getBattingCard()) {
					row_ids = row_ids + 1;
//					if(CricketFunctions.isImpactPlayer(match.getEventFile().getEvents(), whichInning, bc.getPlayerId()).equalsIgnoreCase(CricketUtil.YES)) {
//						CricketFunctions.DoadWriteCommandToAllViz(
//								"-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDataGrp$CardAll$Data$Data$DataGrp$Row"
//										+ row_id + "$RowAnimation$Select_Star*FUNCTION*Omo*vis_con SET 1 \0",print_writers);
//					} else {
//						CricketFunctions.DoadWriteCommandToAllViz(
//								"-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDataGrp$CardAll$Data$Data$DataGrp$Row"
//										+ row_id + "$RowAnimation$Select_Star*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
//					}
					
					switch (config.getBroadcaster().toUpperCase()) {
					case Constants.TEST_T20:
						if (bc.getStatus().toUpperCase().equalsIgnoreCase(CricketUtil.OUT)) {
							out_not = "";
						} else {
							out_not = "*";
						}
						break;
					}
					
					switch (config.getBroadcaster().toUpperCase()) {
					case Constants.BAN_AFG_SERIES: case Constants.WCL: case Constants.ACC: case Constants.PAK_U19:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
								+ row_ids + "$RowAnimation$Select_Star*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
						break;
					}
					
					
					switch (bc.getStatus().toUpperCase()) {
					case CricketUtil.STILL_TO_BAT:
						switch (config.getBroadcaster().toUpperCase()) {
						case Constants.TEST_T20:
							omo_numb = 1;
							break;
						default:
							omo_numb = 0;
							break;
						}
						
						cont_name = "$Dehighlight";
						
						if(bc.getHowOut() != null) {
							if(bc.getHowOut().toUpperCase().equalsIgnoreCase(CricketUtil.RETIRED_HURT)) {
								//System.out.println(bc.getStatus());
								batting_size+=1;
								
								switch (config.getBroadcaster().toUpperCase()) {
								case Constants.BAN_AFG_SERIES: case Constants.WCL:
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_ids 
											+ "$RowAnimation$Select" + cont_name + "$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_ids 
											+ "$RowAnimation$Select" + cont_name + "$img_Text2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_TEXT2 + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
									break;
								}
								
//								if(cont_name.equalsIgnoreCase("$Dehighlight")) {
//									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
//											+ "$Name_GRP$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 + IndexController.whichBase + "\0",print_writers);
//									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
//											+ "$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 + IndexController.whichBase + "\0",print_writers);
//									
//								}else if(cont_name.equalsIgnoreCase("$Highlight")) {
//									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
//											+ "$Base$img_Base2*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE2 + IndexController.whichBase + "\0",print_writers);
//									
//									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
//											+ "$Name_GRP$img_Text2*TEXTURE*IMAGE SET " + Constants.TEST_T20_TEXT2 + IndexController.whichBase + "\0",print_writers);
//									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
//											+ "$imgText2*TEXTURE*IMAGE SET " + Constants.TEST_T20_TEXT2 + IndexController.whichBase + "\0",print_writers);
//								}
								switch (config.getBroadcaster().toUpperCase()) {
								case Constants.TEST_T20:
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
											+ "$Name_GRP$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 + (IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") + "\0",print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
											+ "$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 + (IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") + "\0",print_writers);
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$DataGrp"
											+ "*FUNCTION*Grid*num_row SET " + batting_size + " \0", print_writers);
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids 
											+ "$select_BatRowType*FUNCTION*Omo*vis_con SET " + String.valueOf(omo_numb) + " \0", print_writers);
											
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name + 
												"$txt_BatterName*GEOM*TEXT SET " + bc.getPlayer().getTicker_name() + " \0", print_writers);
												
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name + 
											"$txt_Figures*GEOM*TEXT SET " + bc.getRuns() + "\0", print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name + 
											"$txt_Overs*GEOM*TEXT SET " + bc.getBalls() + "\0", print_writers);
									break;
								default:
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp"
												+ "*FUNCTION*Grid*num_row SET " + batting_size + " \0",print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
												+ row_ids + "$RowAnimation$Select*FUNCTION*Omo*vis_con SET " + String.valueOf(omo_numb) + " \0",print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
												+ row_ids + "$RowAnimation$Select" + cont_name + "$txt_PlayerName*GEOM*TEXT SET " + bc.getPlayer().getTicker_name() + "\0",print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
												+ row_ids + "$RowAnimation$Select" + cont_name + "$txt_Data1*GEOM*TEXT SET " + bc.getRuns() + "\0",print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
												+ row_ids + "$RowAnimation$Select" + cont_name + "$txt_Star*ACTIVE SET 0\0",print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
												+ row_ids + "$RowAnimation$Select" + cont_name + "$txt_Data2*GEOM*TEXT SET " + String.valueOf(bc.getBalls()) + "\0",print_writers);
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
												+ row_ids + "$RowAnimation$Select*FUNCTION*Omo SET 0\0",print_writers);
									break;
								}
								
//								if(CricketFunctions.isImpactPlayer(match.getEventFile().getEvents(), whichInning, bc.getPlayerId()).equalsIgnoreCase(CricketUtil.YES)) {
//									CricketFunctions.DoadWriteCommandToAllViz(
//											"-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
//													+ row_id + "$RowAnimation$Select*FUNCTION*Omo SET 1\0",print_writers);
//								}else {
//									CricketFunctions.DoadWriteCommandToAllViz(
//											"-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
//													+ row_id + "$RowAnimation$Select*FUNCTION*Omo SET 0\0",print_writers);
//								}
							}else if(bc.getHowOut().toUpperCase().equalsIgnoreCase(CricketUtil.ABSENT_HURT)) {
								batting_size+=1;
								
								switch (config.getBroadcaster().toUpperCase()) {
								case Constants.TEST_T20:
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
											+ "$Name_GRP$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 + (IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") + "\0",print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
											+ "$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 + (IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") + "\0",print_writers);
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$DataGrp"
											+ "*FUNCTION*Grid*num_row SET " + batting_size + " \0", print_writers);
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids 
											+ "$select_BatRowType*FUNCTION*Omo*vis_con SET " + String.valueOf(omo_numb) + " \0", print_writers);
											
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name + 
												"$txt_BatterName*GEOM*TEXT SET " + bc.getPlayer().getTicker_name() + " \0", print_writers);
												
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name + 
											"$txt_Figures*GEOM*TEXT SET " + bc.getRuns() + "\0", print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name + 
											"$txt_Overs*GEOM*TEXT SET " + bc.getBalls() + "\0", print_writers);
									break;
								default:
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp"
												+ "*FUNCTION*Grid*num_row SET " + batting_size + " \0",print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
												+ row_ids + "*ACTIVE SET 1 \0",print_writers);
	
	//								CricketFunctions.DoadWriteCommandToAllViz(
	//										"-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
	//												+ row_id + "$RowAnimation$Select" + cont_name + "$img_Base2*TEXTURE*IMAGE SET "
	//												+ base_path + "2/" + "KCL" + "\0",print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
												+ row_ids + "$RowAnimation$Select*FUNCTION*Omo*vis_con SET " + String.valueOf(omo_numb) + " \0",print_writers);
	
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
												+ row_ids + "$RowAnimation$Select" + cont_name + "$txt_PlayerName*GEOM*TEXT SET " + bc.getPlayer().getTicker_name() + "\0",print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
												+ row_ids + "$RowAnimation$Select" + cont_name + "$txt_Data1*GEOM*TEXT SET " + bc.getRuns() + "\0",print_writers);
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
												+ row_ids + "$RowAnimation$Select" + cont_name + "$txt_Star*ACTIVE SET 0\0",print_writers);
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
												+ row_ids + "$RowAnimation$Select" + cont_name + "$txt_Data2*GEOM*TEXT SET " + String.valueOf(bc.getBalls()) + "\0",print_writers);
									
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
												+ row_ids + "$RowAnimation$Select*FUNCTION*Omo SET 0\0",print_writers);
									break;
								}
								
//								if(CricketFunctions.isImpactPlayer(match.getEventFile().getEvents(), whichInning, bc.getPlayerId()).equalsIgnoreCase(CricketUtil.YES)) {
//									CricketFunctions.DoadWriteCommandToAllViz(
//											"-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
//													+ row_id + "$RowAnimation$Select*FUNCTION*Omo SET 1\0",print_writers);
//								}else {
//									CricketFunctions.DoadWriteCommandToAllViz(
//											"-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
//													+ row_id + "$RowAnimation$Select*FUNCTION*Omo SET 0\0",print_writers);
//								}
							}
						}
						break;
					default :
						String Out_not = "";
						switch (config.getBroadcaster().toUpperCase()) {
						case Constants.TEST_T20:
							switch (bc.getStatus().toUpperCase()) {
							case CricketUtil.OUT:
								omo_numb = 1;
								Out_not = "";
								cont_name = "$Dehighlight";
								batting_size = batting_size + 1;
//								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp"
//											+ "*FUNCTION*Grid*num_row SET " + batting_size + " \0",print_writers);
								
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
										+ "$Name_GRP$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 + (IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") + "\0",print_writers);
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
										+ "$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 + (IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") + "\0",print_writers);
								
								break;
							case CricketUtil.NOT_OUT:
								omo_numb = 2;
								Out_not = "*";
								cont_name = "$Highlight";
								batting_size = batting_size + 1;
								
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
										+ "$Base$img_Base2*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE2 + IndexController.whichBase + "\0",print_writers);
								
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
										+ "$Name_GRP$img_Text2*TEXTURE*IMAGE SET " + Constants.TEST_T20_TEXT2 + IndexController.whichBase + "\0",print_writers);
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
										+ "$imgText2*TEXTURE*IMAGE SET " + Constants.TEST_T20_TEXT2 + IndexController.whichBase + "\0",print_writers);
								
								break;
							}
							
//							if(cont_name.equalsIgnoreCase("$Dehighlight")) {
//								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
//										+ "$Name_GRP$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 + IndexController.whichBase + "\0",print_writers);
//								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
//										+ "$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 + IndexController.whichBase + "\0",print_writers);
//								
//							}else if(cont_name.equalsIgnoreCase("$Highlight")) {
//								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
//										+ "$Base$img_Base2*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE2 + IndexController.whichBase + "\0",print_writers);
//								
//								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
//										+ "$Name_GRP$img_Text2*TEXTURE*IMAGE SET " + Constants.TEST_T20_TEXT2 + IndexController.whichBase + "\0",print_writers);
//								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name
//										+ "$imgText2*TEXTURE*IMAGE SET " + Constants.TEST_T20_TEXT2 + IndexController.whichBase + "\0",print_writers);
//							}
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$DataGrp"
									+ "*FUNCTION*Grid*num_row SET " + batting_size + " \0", print_writers);
							break;
						default:
							switch (bc.getStatus().toUpperCase()) {
							case CricketUtil.OUT:
								omo_numb = 0;
								cont_name = "$Dehighlight";
								batting_size = batting_size + 1;
//								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp"
//											+ "*FUNCTION*Grid*num_row SET " + batting_size + " \0",print_writers);
								break;
							case CricketUtil.NOT_OUT:
								omo_numb = 1;
								cont_name = "$Highlight";
								batting_size = batting_size + 1;
								
								break;
							}
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp"
									+ "*FUNCTION*Grid*num_row SET " + batting_size + " \0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
									+ row_ids + "*ACTIVE SET 1 \0",print_writers);
							break;
						}
						
						switch (config.getBroadcaster().toUpperCase()) {
						case Constants.BAN_AFG_SERIES: case Constants.WCL:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_ids + 
									"$RowAnimation$Select" + cont_name + "$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_ids + 
									"$RowAnimation$Select" + cont_name + "$img_Text2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_TEXT2 + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
							break;
						case Constants.PAK_U19:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_ids + 
									"$RowAnimation$Select" + cont_name + "$img_Base2*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
							break;
						}
						
						switch (config.getBroadcaster().toUpperCase()) {
						case Constants.TEST_T20:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$DataGrp"
									+ "*FUNCTION*Grid*num_row SET " + batting_size + " \0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids 
									+ "$select_BatRowType*FUNCTION*Omo*vis_con SET " + String.valueOf(omo_numb) + " \0", print_writers);
									
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name + 
										"$txt_BatterName*GEOM*TEXT SET " + bc.getPlayer().getTicker_name() + " \0", print_writers);
										
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name + 
									"$txt_Figures*GEOM*TEXT SET " + bc.getRuns() + Out_not + "\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name + 
									"$txt_Overs*GEOM*TEXT SET " + bc.getBalls() + "\0", print_writers);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
										+ row_ids + "$RowAnimation$Select*FUNCTION*Omo*vis_con SET " + String.valueOf(omo_numb) + " \0",print_writers);

							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
										+ row_ids + "$RowAnimation$Select" + cont_name + "$txt_PlayerName*GEOM*TEXT SET " + bc.getPlayer().getTicker_name() + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
										+ row_ids + "$RowAnimation$Select" + cont_name + "$txt_Data1*GEOM*TEXT SET " + bc.getRuns() + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
										+ row_ids + "$RowAnimation$Select" + cont_name + "$txt_Data2*GEOM*TEXT SET " + String.valueOf(bc.getBalls()) + "\0",print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Main*FUNCTION*ControlObject*in SET ON " + "vBatImpact" + row_ids + " SET " + "0" + "\0",print_writers);
							break;
						}
						
//						if(CricketFunctions.isImpactPlayer(match.getEventFile().getEvents(), whichInning, 
//								bc.getPlayerId()).equalsIgnoreCase(CricketUtil.YES)) {
//							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Main*FUNCTION*ControlObject*in SET ON " + "vBatImpact" + 
//								row_id + " SET " + "1" + "\0",print_writers);
//						}else {
//							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Main*FUNCTION*ControlObject*in SET ON " + "vBatImpact" + 
//									row_id + " SET " + "0" + "\0",print_writers);
//						}
						
						switch (config.getBroadcaster().toUpperCase()) {
						case Constants.BAN_AFG_SERIES: case Constants.WCL: case Constants.ACC: case Constants.PAK_U19:
							if (bc.getStatus().toUpperCase().equalsIgnoreCase(CricketUtil.OUT)) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
											+ row_ids + "$RowAnimation$Select" + cont_name + "$txt_Star*ACTIVE SET 0 \0",print_writers);
							} else {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
											+ row_ids + "$RowAnimation$Select" + cont_name + "$txt_Star*ACTIVE SET 1 \0",print_writers);
							}
							break;
						case Constants.TEST_T20:
							if (bc.getStatus().toUpperCase().equalsIgnoreCase(CricketUtil.OUT)) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name + 
										"$txt_NotOutStar*GEOM*TEXT SET \0", print_writers);
							} else {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_ids + cont_name + 
										"$txt_NotOutStar*GEOM*TEXT SET *\0", print_writers);
							}
							break;
						}
						break;
					}
				}
				break;
			case "Alt_F1":
				int row_id=0;
				String con_name = "",grps = "";
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDataGrp$CardAll$Header$img_Logo*TEXTURE*IMAGE SET "
							+ Constants.BAN_AFG_SERIES_LOGO + team.getTeamBadge() + "\0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Header$TeamNameGrp$txt_FirstName"
							+ "*GEOM*TEXT SET " + "" + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Header$TeamNameGrp$txt_LastName"
							+ "*GEOM*TEXT SET " + player.getFull_name() + "\0",print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDesign$img_Base1*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_BASE1 + team.getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDataGrp$CardAll$Header$img_Logo*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_FLAG + team.getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Header$TeamNameGrp$txt_LastName"
							+ "*GEOM*TEXT SET " + player.getTicker_name() + "\0",print_writers);
					break;
				case Constants.ACC: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bating$AllDataGrp$CardAll$Header$img_Logo*TEXTURE*IMAGE SET "
							+ Constants.ACC_FLAG + team.getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Header$TeamNameGrp$txt_LastName"
							+ "*GEOM*TEXT SET " + player.getTicker_name() + "\0",print_writers);
					break;
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Header$img_Logo"
							+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + inning.getBatting_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Header$TeamNameGrp$txt_LastName"
							+ "*GEOM*TEXT SET " + player.getTicker_name() + "\0",print_writers);
					break;
				}
				
				for(BatBallGriff gf :CricketFunctions.getBatBallGriff(player, CricketUtil.BATSMAN, FirstPlayerId, team, headToHead, matchAllData)){
					
					grps = "";
					row_id++;
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp"
								+ "*FUNCTION*Grid*num_row SET " + row_id + " \0",print_writers);
					
					if(gf.getMatchNumber().equalsIgnoreCase(matchAllData.getMatch().getMatchFileName().replace(".json", ""))) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
									+ row_id + "$RowAnimation$Select*FUNCTION*Omo*vis_con SET 1\0",print_writers);
						con_name = "$Highlight";
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
									+ row_id + "$RowAnimation$Select*FUNCTION*Omo*vis_con SET 0\0",print_writers);
						con_name = "$Dehighlight";
					}
					
					switch (config.getBroadcaster().toUpperCase()) {
					case Constants.BAN_AFG_SERIES: //case Constants.WCL:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_id + 
								"$RowAnimation$Select" + con_name + "$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + team.getTeamBadge() + "\0",print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_id + 
								"$RowAnimation$Select" + con_name + "$img_Text2*TEXTURE*IMAGE SET "+ Constants.BAN_AFG_SERIES_TEXT2 + team.getTeamBadge() + "\0",print_writers);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_id + 
								"$RowAnimation$Select" + con_name + "$txt_PlayerName*GEOM*TEXT SET " + getOrdinalMatch(gf.getMatchNumber()).toUpperCase() + " T20I" + "\0",print_writers);
						
						break;
					case Constants.PAK_U19:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_id + 
								"$RowAnimation$Select" + con_name + "$img_Base2*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + team.getTeamBadge() + "\0",print_writers);
						break;
					case Constants.AFG_SERIES:
						if(gf.getMatchIdent().contains("FINAL")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_id + 
									"$RowAnimation$Select" + con_name + "$txt_PlayerName*GEOM*TEXT SET v " + gf.getOpponentTeam().getTeamName4() + ", FINAL" + "\0",print_writers);
						}else {
							if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.ODI)) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_id + 
										"$RowAnimation$Select" + con_name + "$txt_PlayerName*GEOM*TEXT SET v " + gf.getOpponentTeam().getTeamName4() + ", "
										+ getOrdinalMatch(gf.getMatchNumber()).toUpperCase() + " ODI" + "\0",print_writers);
							}else if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.IT20)) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_id + 
										"$RowAnimation$Select" + con_name + "$txt_PlayerName*GEOM*TEXT SET " + getOrdinalMatch(gf.getMatchNumber()).toUpperCase() + " T20I" + "\0",print_writers);
							}else if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.TEST)) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_id + 
										"$RowAnimation$Select" + con_name + "$txt_PlayerName*GEOM*TEXT SET " + getOrdinalMatch(gf.getMatchNumber()).toUpperCase() + " TEST" + " - " + 
										CricketFunctions.ordinal(gf.getInningNumber()) + " INNS" + "\0",print_writers);
							}
						}
						break;
					default:
						
//						for(Fixture fix : IndexController.session_fixture){
//							if(fix.getMatchfilename().equalsIgnoreCase(gf.getMatchNumber())) {
//								grps = fix.getTeamgroup();
//							}
//						}
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_id + 
								"$RowAnimation$Select" + con_name + "$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + team.getTeamBadge() + "\0",print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_id + 
								"$RowAnimation$Select" + con_name + "$img_Text2*TEXTURE*IMAGE SET "+ Constants.BAN_AFG_SERIES_TEXT2 + team.getTeamBadge() + "\0",print_writers);
						
						if(gf.getMatchIdent().contains("SEMI-FINAL 1")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_id + 
									"$RowAnimation$Select" + con_name + "$txt_PlayerName*GEOM*TEXT SET v " + gf.getOpponentTeam().getTeamName3() + ", SF 1" + "\0",print_writers);
						}else if(gf.getMatchIdent().contains("SEMI-FINAL 2")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_id + 
									"$RowAnimation$Select" + con_name + "$txt_PlayerName*GEOM*TEXT SET v " + gf.getOpponentTeam().getTeamName3() + ", SF 2" + "\0",print_writers);
						}else if(gf.getMatchIdent().contains("FINAL")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_id + 
									"$RowAnimation$Select" + con_name + "$txt_PlayerName*GEOM*TEXT SET v " + gf.getOpponentTeam().getTeamName3() + ", FINAL" + "\0",print_writers);
						}else {
//							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_id + 
//									"$RowAnimation$Select" + con_name + "$txt_PlayerName*GEOM*TEXT SET v " + gf.getOpponentTeam().getTeamName4() + (grps!= null ? ", " + grps.replace("GROUP", "GRP") : "") + "\0",print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + row_id + 
									"$RowAnimation$Select" + con_name + "$txt_PlayerName*GEOM*TEXT SET v " + gf.getOpponentTeam().getTeamName3() + "\0",print_writers);
						}
						break;
					}
					
					
					if(gf.getStatus().equalsIgnoreCase(CricketUtil.STILL_TO_BAT)) {
						if(gf.getBallsFaced() != 0) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
										+ row_id + "$RowAnimation$Select" + con_name + "$txt_Data1*GEOM*TEXT SET " + gf.getRuns() + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
										+ row_id + "$RowAnimation$Select" + con_name + "$txt_Data2*GEOM*TEXT SET " + gf.getBallsFaced() + "\0",print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
										+ row_id + "$RowAnimation$Select" + con_name + "$txt_Data1*GEOM*TEXT SET \0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
										+ row_id + "$RowAnimation$Select" + con_name + "$txt_Data2*GEOM*TEXT SET DNB\0",print_writers);
						}
					}else if(gf.getStatus().equalsIgnoreCase(CricketUtil.NOT_OUT)) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
									+ row_id + "$RowAnimation$Select" + con_name + "$txt_Data1*GEOM*TEXT SET " + gf.getRuns() + "*" + "\0",print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
									+ row_id + "$RowAnimation$Select" + con_name + "$txt_Data2*GEOM*TEXT SET " + gf.getBallsFaced() + "\0",print_writers);
					}else if(gf.getStatus().equalsIgnoreCase(CricketUtil.OUT)) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
									+ row_id + "$RowAnimation$Select" + con_name + "$txt_Data1*GEOM*TEXT SET " + gf.getRuns() + "\0",print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
									+ row_id + "$RowAnimation$Select" + con_name + "$txt_Data2*GEOM*TEXT SET " + gf.getBallsFaced() + "\0",print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
									+ row_id + "$RowAnimation$Select" + con_name + "$txt_Data1*GEOM*TEXT SET \0",print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row"
									+ row_id + "$RowAnimation$Select" + con_name + "$txt_Data2*GEOM*TEXT SET " + gf.getStatus() + "\0",print_writers);
					}
				}
				break;
			case "Alt_F2":
			    int row_no = 0;
			    String ident = "", grp = "";
			    rowId = 0;
			    
			    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 1 \0",print_writers);
			    
			    switch (config.getBroadcaster().toUpperCase()) {
			    case Constants.BAN_AFG_SERIES: case Constants.WCL:
			        CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bowling$AllDataGrp$CardAll$Header$img_Logo*TEXTURE*IMAGE SET " 
			        		+ Constants.BAN_AFG_SERIES_LOGO + team.getTeamBadge() + "\0", print_writers);
			        CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Header$TeamNameGrp$"
			        		+ "txt_FirstName*GEOM*TEXT SET " + "" + "\0",print_writers);
			        CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Header$TeamNameGrp$"
				    		+ "txt_LastName*GEOM*TEXT SET " + player.getFull_name() + "\0", print_writers);
			        break;
			    case Constants.PAK_U19:
			    	CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bowling$AllDataGrp$CardAll$Header$img_Logo*TEXTURE*IMAGE SET "
			        		+ Constants.PAK_U19_FLAG + team.getTeamBadge() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bowling$AllDesign$img_Base1*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_BASE1 + team.getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Header$TeamNameGrp$"
				    		+ "txt_LastName*GEOM*TEXT SET " + player.getTicker_name() + "\0", print_writers);
					break;
			    case Constants.ACC: 
			        CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bowling$AllDataGrp$CardAll$Header$img_Logo*TEXTURE*IMAGE SET "
			        		+ Constants.ACC_FLAG + team.getTeamBadge() + "\0", print_writers);
			        CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Header$TeamNameGrp$"
				    		+ "txt_LastName*GEOM*TEXT SET " + player.getTicker_name() + "\0", print_writers);
			        break;
			    case Constants.AFG_SERIES:
			    	CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Header$img_Logo"
							+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + team.getTeamBadge() + "\0",print_writers);
			    	CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Header$TeamNameGrp$"
				    		+ "txt_LastName*GEOM*TEXT SET " + player.getTicker_name() + "\0", print_writers);
			    	break;
			    }

			   
			    Map<String, java.util.List<HeadToHeadPlayer>> matchWiseH2H = new LinkedHashMap<>();
			    //Map<String, HeadToHeadPlayer> selectedPlayerH2H = new LinkedHashMap<>();
			    Map<String, List<HeadToHeadPlayer>> selectedPlayerH2H = new LinkedHashMap<>();
			    
			    for (HeadToHeadPlayer h2h : headToHead) {

			        if (h2h.getTeam() == null || h2h.getTeam().getTeamName4() == null) {
			            continue;
			        }

			        if (!h2h.getTeam().getTeamName4().equalsIgnoreCase(team.getTeamName4())) {
			            continue;
			        }

			        String matchFileName = h2h.getMatchFileName();

			        if (matchFileName == null || matchFileName.trim().isEmpty()) {
			            continue;
			        }

			        String matchKey = matchFileName.toUpperCase();

			        if (!matchWiseH2H.containsKey(matchKey)) {
			            matchWiseH2H.put(matchKey, new java.util.ArrayList<HeadToHeadPlayer>());
			        }

			        matchWiseH2H.get(matchKey).add(h2h);


//			        if (h2h.getPlayerId() == player.getPlayerId()) {
//			        	selectedPlayerH2H.put(matchKey, h2h);
//			        	System.out.println("SELECTED PLAYER H2H -> " + h2h);
//			        }
			        if (h2h.getPlayerId() == player.getPlayerId()) {
			            selectedPlayerH2H.computeIfAbsent(matchKey, k -> new ArrayList<>()).add(h2h);
			            System.out.println("SELECTED PLAYER H2H -> " + h2h);
			            System.out.println("INN NUMBER -> " + h2h.getInningNumber());
			        }
			    }

			    for (Map.Entry<String, java.util.List<HeadToHeadPlayer>> entry : matchWiseH2H.entrySet()) {

			        String matchKey = entry.getKey();

			        java.util.List<HeadToHeadPlayer> matchRecords = entry.getValue();			    
			        //HeadToHeadPlayer h2h = selectedPlayerH2H.get(matchKey);
			        List<HeadToHeadPlayer> selectedRecords = selectedPlayerH2H.get(matchKey);
			        
			        if (selectedRecords != null && !selectedRecords.isEmpty()) {
			            for (HeadToHeadPlayer h2h : selectedRecords) {
			                row_no++;
			                
			                String MatchName = h2h.getMatchFileName();
				            ident = "";
				            File setupFile = new File(CricketUtil.CRICKET_DIRECTORY + CricketUtil.SETUP_DIRECTORY + h2h.getMatchFileName());

				            if (setupFile.exists()) {
				                ident = new ObjectMapper().readValue(new InputStreamReader(new FileInputStream(setupFile),StandardCharsets.UTF_8),Setup.class).getMatchIdent();
				            }
				            
				            switch (config.getBroadcaster().toUpperCase()) {
				            case Constants.BAN_AFG_SERIES: //case Constants.WCL:
				                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                		+ "$RowAnimation$Select$Dehighlight$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + team.getTeamBadge() + "\0", print_writers);
				                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                		+ "$RowAnimation$Select$Dehighlight$img_Text2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_TEXT2 + team.getTeamBadge() + "\0", print_writers);

				                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET " + getOrdinalMatch(h2h.getMatchFileName().replace(".json", "")).toUpperCase() + " T20I" 
				                		+ "\0", print_writers);
				                break;

				            case Constants.AFG_SERIES:
				            	if(h2h.getMatchFileName().replace(".json", "").contains("FINAL")) {
				            		CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET v " + h2h.getOpponentTeam().getTeamName4() + ", FINAL" + "\0", print_writers);
								}else {
									if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.ODI)) {
										CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
					                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET v " + h2h.getOpponentTeam().getTeamName4() + ", " 
						            			+ getOrdinalMatch(h2h.getMatchFileName().replace(".json", "")).toUpperCase() + " ODI" + "\0", print_writers);
									}else if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.IT20)) {
										CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
					                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET " + getOrdinalMatch(h2h.getMatchFileName().replace(".json", "")).toUpperCase() 
					                    		+ " T20I" + "\0", print_writers);
									}else if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.TEST)) {
										CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
					                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET " + getOrdinalMatch(h2h.getMatchFileName().replace(".json", "")).toUpperCase() 
					                    		+ " TEST" + " - " + CricketFunctions.ordinal(h2h.getInningNumber()) + " INNS" + "\0", print_writers);
									}
								}
								break;
				            default:
				            	 CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
					                		+ "$RowAnimation$Select$Dehighlight$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + team.getTeamBadge() + "\0", print_writers);
					                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
					                		+ "$RowAnimation$Select$Dehighlight$img_Text2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_TEXT2 + team.getTeamBadge() + "\0", print_writers);

					                
				                grp = "";
				                for (Fixture fix : IndexController.session_fixture) {
				                    if (fix.getMatchfilename().equalsIgnoreCase(h2h.getMatchFileName().replace(".json", ""))) {
				                        grp = fix.getTeamgroup();
				                        break;
				                    }
				                }

				                if (ident.contains("SEMI-FINAL 1")) {
				                    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET v " + h2h.getOpponentTeam().getTeamName3() + ", SF 1" + "\0", print_writers);
				                } else if (ident.contains("SEMI-FINAL 2")) {
				                    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET v " + h2h.getOpponentTeam().getTeamName3() + ", SF 2" + "\0", print_writers);
				                } else if (ident.contains("FINAL")) {
				                    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET v " + h2h.getOpponentTeam().getTeamName3() + ", FINAL" + "\0", print_writers);
				                } else {
//				                    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
//				                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET v " + h2h.getOpponentTeam().getTeamName4() + (grp != null ? ", " 
//				                    		+ grp.replace("GROUP","GRP"): "") + "\0", print_writers);
				                    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET v " + h2h.getOpponentTeam().getTeamName3() + "\0", print_writers);
				                }

				                break;
				            }
				            
				            CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				            		+ "$RowAnimation$Select*FUNCTION*Omo*vis_con SET 0\0", print_writers);
				            CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp"
				            		+ "*FUNCTION*Grid*num_row SET " + row_no + "\0", print_writers);
				            CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$Row" 
				            		+ row_no + "*ACTIVE SET 1 \0", print_writers);
				            
				            if (h2h.getBallsBowled() == 0) {
				                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                		+ "$RowAnimation$Select$Dehighlight$txt_Data1*GEOM*TEXT SET \0", print_writers);
				                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                		+ "$RowAnimation$Select$Dehighlight$txt_Data2*GEOM*TEXT SET DNB\0", print_writers);
				            } else {
				                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                		+ "$RowAnimation$Select$Dehighlight$txt_Data1*GEOM*TEXT SET " + h2h.getWickets() + "-" + h2h.getRunsConceded() + "\0", print_writers);
				                if (h2h.getBallsBowled() % 6 == 0) {
				                    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                    		+ "$RowAnimation$Select$Dehighlight$txt_Data2*GEOM*TEXT SET " + (h2h.getBallsBowled() / 6) + "\0", print_writers);
				                } else {
				                    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                    		+ "$RowAnimation$Select$Dehighlight$txt_Data2" + "*GEOM*TEXT SET " + (h2h.getBallsBowled() / 6) + "." + (h2h.getBallsBowled() % 6) + "\0",print_writers);
				                }
				            }
				            
			            }
			        }else {
			        	HeadToHeadPlayer matchReference = null;
			            for (HeadToHeadPlayer temp : matchRecords) {
			                if (temp.getTeam() != null && temp.getTeam().getTeamName4() != null
			                        && temp.getTeam().getTeamName4().equalsIgnoreCase(team.getTeamName4())) {

			                    matchReference = temp;
			                    break;
			                }
			            }

			            if (matchReference == null) {
			                continue;
			            }

			            row_no++;
			            ident = "";

			            File setupFile = new File(CricketUtil.CRICKET_DIRECTORY + CricketUtil.SETUP_DIRECTORY + matchReference.getMatchFileName());

			            if (setupFile.exists()) {
			                ident = new ObjectMapper().readValue(new InputStreamReader(new FileInputStream(setupFile),StandardCharsets.UTF_8),Setup.class).getMatchIdent();
			            }

			            switch (config.getBroadcaster().toUpperCase()) {
			            case Constants.BAN_AFG_SERIES: //case Constants.WCL:
			                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                		+ "$RowAnimation$Select$Dehighlight$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + team.getTeamBadge() + "\0", print_writers);
			                
			                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                		+ "$RowAnimation$Select$Dehighlight$img_Text2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_TEXT2 + team.getTeamBadge() + "\0", print_writers);
			                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET " + getOrdinalMatch(matchReference.getMatchFileName().replace(".json", "")).toUpperCase() 
			                		+ " T20I" + "\0", print_writers);
			                break;
			            case Constants.AFG_SERIES:
			            	if(matchReference.getMatchFileName().replace(".json", "").contains("FINAL")) {
			            		CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET v " + matchReference.getOpponentTeam().getTeamName4() + ", FINAL" + "\0", print_writers);
							}else {
								if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.ODI)) {
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET v " + matchReference.getOpponentTeam().getTeamName4() + ", " 
					            			+ getOrdinalMatch(matchReference.getMatchFileName().replace(".json", "")).toUpperCase() + " ODI" + "\0", print_writers);
								}else if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.IT20)) {
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET " + getOrdinalMatch(matchReference.getMatchFileName().replace(".json", "")).toUpperCase() 
				                    		+ " T20I" + "\0", print_writers);
								}else if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.TEST)) {
									CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET " + getOrdinalMatch(matchReference.getMatchFileName().replace(".json", "")).toUpperCase() 
				                    		+ " TEST" + " - " + CricketFunctions.ordinal(matchReference.getInningNumber()) + " INNS" + "\0", print_writers);
								}
							}
							break;
			            default:
			            	CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			            			+ "$RowAnimation$Select$Dehighlight$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + team.getTeamBadge() + "\0", print_writers);
			                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                		+ "$RowAnimation$Select$Dehighlight$img_Text2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_TEXT2 + team.getTeamBadge() + "\0", print_writers);
			                
			                grp = "";
			                for (Fixture fix : IndexController.session_fixture) {
			                    if (fix.getMatchfilename().equalsIgnoreCase(matchReference.getMatchFileName().replace(".json", ""))) {
			                        grp = fix.getTeamgroup();
			                        break;
			                    }
			                }

			                if (ident.contains("SEMI-FINAL 1")) {
			                    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET v " + matchReference.getOpponentTeam().getTeamName3() + ", SF 1" + "\0", print_writers);
			                    
			                } else if (ident.contains("SEMI-FINAL 2")) {
			                    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET v " + matchReference.getOpponentTeam().getTeamName3() + ", SF 2"+ "\0",print_writers);

			                } else if (ident.contains("FINAL")) {
			                    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET v " + matchReference.getOpponentTeam().getTeamName3() + ", FINAL" + "\0",print_writers);

			                } else {
//			                    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side"+ WhichSide+ "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
//			                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET v " + matchReference.getOpponentTeam().getTeamName3() + (grp != null ? ", " 
//			                    		+ grp.replace("GROUP", "GRP") : "") + "\0",print_writers);
			                	CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                    		+ "$RowAnimation$Select$Dehighlight$txt_PlayerName*GEOM*TEXT SET v " + matchReference.getOpponentTeam().getTeamName3() + "\0", print_writers);
			                }

			                break;
			            }

			            CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			            		+ "$RowAnimation$Select*FUNCTION*Omo*vis_con SET 0\0",print_writers);
			            CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp"
			            		+ "*FUNCTION*Grid*num_row SET " + row_no + "\0", print_writers);
			            CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$Row" 
			            		+ row_no + "*ACTIVE SET 1 \0", print_writers);
			            
			            //DNP DATA
			            CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			            		+ "$RowAnimation$Select$Dehighlight$txt_Data1*GEOM*TEXT SET \0",print_writers);
			            CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			            		+ "$RowAnimation$Select$Dehighlight$txt_Data2*GEOM*TEXT SET DNP\0",print_writers);
			        }
			    }


			    boolean playerIsInBoc = false;
			    if (inning.getBowlingCard() != null) {
			        for (BowlingCard boc : inning.getBowlingCard()) {
			            if (boc.getPlayerId() == player.getPlayerId()) {
			                playerIsInBoc = true;
			                row_no++;

			                switch (config.getBroadcaster().toUpperCase()) {
			                case Constants.BAN_AFG_SERIES: //case Constants.WCL:
			                    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side"+ WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                    		+ "$RowAnimation$Select$Dehighlight$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + team.getTeamBadge() + "\0", print_writers);
			                    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                    		+ "$RowAnimation$Select$Dehighlight$img_Text2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_TEXT2 + team.getTeamBadge() + "\0", print_writers);
			                    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                    		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET " + getOrdinalMatch(matchAllData.getMatch().getMatchFileName().replace(".json", "")).toUpperCase() 
			                    		+ " T20I" + "\0", print_writers);
			                    break;
			                case Constants.PAK_U19:
			                	CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side"+ WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                    		+ "$RowAnimation$Select$Dehighlight$img_Base2*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + team.getTeamBadge() + "\0", print_writers);
								break;
			                case Constants.AFG_SERIES:
			                	if(matchAllData.getMatch().getMatchFileName().replace(".json", "").contains("FINAL")) {
				            		CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
				                    		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET v " + inning.getBowling_team().getTeamName4() + ", FINAL" + "\0", print_writers);
								}else {
									if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.ODI)) {
										CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
					                    		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET v " + inning.getBowling_team().getTeamName4() + ", " 
						            			+ getOrdinalMatch(matchAllData.getMatch().getMatchFileName().replace(".json", "")).toUpperCase() + " ODI" + "\0", print_writers);
									}else if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.IT20)) {
										CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
					                    		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET " + getOrdinalMatch(matchAllData.getMatch().getMatchFileName().replace(".json", "")).toUpperCase() 
					                    		+ " T20I" + "\0", print_writers);
									}else if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.TEST)) {
										CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
					                    		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET " + getOrdinalMatch(matchAllData.getMatch().getMatchFileName().replace(".json", "")).toUpperCase() 
					                    		+ " TEST" + " - " + CricketFunctions.ordinal((inning.getInningNumber() <= 2 ? 1 : 2)) + " INNS" + "\0", print_writers);
									}
								}
								break;
			                default:
			                	CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                			+ "$RowAnimation$Select$Dehighlight$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + team.getTeamBadge() + "\0", print_writers);

			                    CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                    		+ "$RowAnimation$Select$Dehighlight$img_Text2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_TEXT2 + team.getTeamBadge() + "\0", print_writers);
			                    
			                    grp = "";
			                    for (Fixture fix : IndexController.session_fixture) {
			                        if (fix.getMatchfilename().equalsIgnoreCase(matchAllData.getMatch().getMatchFileName().replace(".json", ""))) {
			                            grp = fix.getTeamgroup();
			                            break;
			                        }
			                    }

			                    if (matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 1")) {
			                        CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                        		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET v " + inning.getBatting_team().getTeamName3() + ", SF 1" + "\0", print_writers);

			                    } else if (matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 2")) {
			                        CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                        		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET v " + inning.getBatting_team().getTeamName3() + ", SF 2" + "\0", print_writers);

			                    } else if (matchAllData.getSetup().getMatchIdent().contains("FINAL")) {
			                        CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                        		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET v " + inning.getBatting_team().getTeamName3() + ", FINAL" + "\0", print_writers);

			                    } else {
//			                        CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side"+ WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
//			                        		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET v " + inning.getBatting_team() .getTeamName3() + (grp != null ? ", " 
//			                        		+ grp.replace("GROUP", "GRP") : "") + "\0", print_writers);
			                    	CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side"+ WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                        		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET v " + inning.getBatting_team() .getTeamName3() + "\0", print_writers);
			                    }

			                    break;
			                }

			                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" 
			                		+ row_no + "$RowAnimation$Select*FUNCTION*Omo*vis_con SET 1\0", print_writers);

			                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp"
			                		+ "*FUNCTION*Grid*num_row SET " + row_no + "\0", print_writers);

			                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$Row" 
			                		+ row_no + "*ACTIVE SET 1 \0",print_writers);

			                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" 
			                		+ row_no + "$RowAnimation$Select$Highlight$txt_Data1*GEOM*TEXT SET " + boc.getWickets() + "-" + boc.getRuns() + "\0", print_writers);

			                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" 
			                		+ row_no + "$RowAnimation$Select$Highlight$txt_Data2*GEOM*TEXT SET " + CricketFunctions.OverBalls(boc.getOvers(),boc.getBalls())+ "\0",print_writers);

			                break;
			            }
			        }
			    }

			    if (!playerIsInBoc) {
			        row_no++;

			        switch (config.getBroadcaster().toUpperCase()) {
			        case Constants.BAN_AFG_SERIES: //case Constants.WCL:
			            CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			            		+ "$RowAnimation$Select$Dehighlight$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + team.getTeamBadge() + "\0", print_writers);
			            CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			            		+ "$RowAnimation$Select$Dehighlight$img_Text2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_TEXT2 + team.getTeamBadge() + "\0",print_writers);
			            CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			            		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET " + getOrdinalMatch(matchAllData.getMatch().getMatchFileName().replace(".json", "")).toUpperCase()
			            		+ " T20I" + "\0",print_writers);
			            break;
			        case Constants.AFG_SERIES: 
			        	if(matchAllData.getMatch().getMatchFileName().replace(".json", "").contains("FINAL")) {
		            		CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
		                    		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET v " + inning.getBowling_team().getTeamName4() + ", FINAL" + "\0", print_writers);
						}else {
							if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.ODI)) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                    		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET v " + inning.getBowling_team().getTeamName4() + ", " 
				            			+ getOrdinalMatch(matchAllData.getMatch().getMatchFileName().replace(".json", "")).toUpperCase() + " ODI" + "\0", print_writers);
							}else if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.IT20)) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                    		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET " + getOrdinalMatch(matchAllData.getMatch().getMatchFileName().replace(".json", "")).toUpperCase() 
			                    		+ " T20I" + "\0", print_writers);
							}else if(matchAllData.getSetup().getMatchType().equalsIgnoreCase(CricketUtil.TEST)) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                    		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET " + getOrdinalMatch(matchAllData.getMatch().getMatchFileName().replace(".json", "")).toUpperCase() 
			                    		+ " TEST" + " - " + CricketFunctions.ordinal((inning.getInningNumber() <= 2 ? 1 : 2)) + " INNS" + "\0", print_writers);
							}
						}
						break;
			        default:
			        	CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" 
			        			+ row_no + "$RowAnimation$Select$Dehighlight$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + team.getTeamBadge() + "\0", print_writers);

			            CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" 
			            		+ row_no + "$RowAnimation$Select$Dehighlight$img_Text2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_TEXT2 + team.getTeamBadge()+ "\0",print_writers);
			            
			            grp = "";
			            for (Fixture fix : IndexController.session_fixture) {
			                if (fix.getMatchfilename().equalsIgnoreCase(matchAllData.getMatch().getMatchFileName().replace(".json", ""))) {
			                    grp = fix.getTeamgroup();
			                    break;
			                }
			            }

			            if (matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 1")) {
			                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET v " + inning.getBatting_team().getTeamName3() + ", SF 1" + "\0", print_writers);

			            } else if (matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 2")) {
			                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET v " + inning.getBatting_team().getTeamName3() + ", SF 2" + "\0", print_writers);
			                
			            } else if (matchAllData.getSetup().getMatchIdent().contains("FINAL")) {
			                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET v " + inning.getBatting_team().getTeamName3() + ", FINAL" + "\0",print_writers);

			            } else {
//			                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
//			                		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET v " + inning.getBatting_team().getTeamName3() + (grp != null ? ", " 
//			                		+ grp.replace("GROUP", "GRP") : "") + "\0", print_writers);
			            	CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                		+ "$RowAnimation$Select$Highlight$txt_PlayerName*GEOM*TEXT SET v " + inning.getBatting_team().getTeamName3() + "\0", print_writers);
			            }

			            break;
			        }

			        CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			        		+ "$RowAnimation$Select*FUNCTION*Omo*vis_con SET 1\0", print_writers);
			        CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp" 
			        		+ "*FUNCTION*Grid*num_row SET " + row_no + "\0", print_writers);
			        CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$Row" 
			        		+ row_no + "*ACTIVE SET 1 \0", print_writers);
			        CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			        		+ "$RowAnimation$Select$Highlight$txt_Data1*GEOM*TEXT SET \0", print_writers);
			        CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			        		+ "$RowAnimation$Select$Highlight$txt_Data2*GEOM*TEXT SET DNP\0", print_writers);

			        List<Player> plyrs = (matchAllData.getSetup().getHomeTeamId() == team.getTeamId() ? matchAllData.getSetup().getHomeSquad() : matchAllData.getSetup().getAwaySquad());

			        for (Player plyr : plyrs) {
			            if (plyr.getPlayerId() == player.getPlayerId()) {
			                CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + row_no 
			                		+ "$RowAnimation$Select$Highlight$txt_Data2*GEOM*TEXT SET DNB\0", print_writers);
			                break;
			            }
			        }
			    }

			    break;
				
			case "Shift_F2":
				int rows_id = 0, omo_numr = 0, i = 0;
				String cont_names = "";
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.TEST_T20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDesign$img_Base1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 + 
							IndexController.whichBase + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDesign$img_Base2*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE2 + 
							IndexController.whichBase + "\0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDataGrp$Header$img_Base1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 + 
							inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDataGrp$Header$img_RightBase*TEXTURE*IMAGE SET " + Constants.TEST_T20_RIGHTBASE + 
							IndexController.whichBase + "\0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDataGrp$Header$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_TEXT1 + 
							IndexController.whichBase + "\0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "*FUNCTION*Omo*vis_con SET 0\0",print_writers);
					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select*FUNCTION*Omo*vis_con SET 1 \0",print_writers);
					break;
				}
				
//				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Main$Select*FUNCTION*Omo*vis_con SET 0 \0",print_writers);
				
				
				switch (config.getBroadcaster().toUpperCase()) {
				case Constants.BAN_AFG_SERIES: case Constants.WCL:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bowling$AllDataGrp$CardAll$Header$img_Logo*TEXTURE*IMAGE SET "
							+ Constants.BAN_AFG_SERIES_LOGO + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Header$TeamNameGrp$txt_FirstName"
							+ "*GEOM*TEXT SET " + "" + "\0",print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Header$TeamNameGrp$txt_LastName"
							+ "*GEOM*TEXT SET " + inning.getBowling_team().getTeamName3() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Header$TeamNameGrp$txt_LastName"
							+ "*GEOM*TEXT SET " + inning.getBowling_team().getTeamName3() + "\0",print_writers);
					break;
				case Constants.PAK_U19:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bowling$AllDesign$img_Base1*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_BASE1 + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bowling$AllDataGrp$CardAll$Header$img_Logo*TEXTURE*IMAGE SET "
							+ Constants.PAK_U19_FLAG + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bowling$AllDataGrp$CardAll$Header$TeamNameGrp$"
							+ "txt_LastName*GEOM*TEXT SET " + inning.getBowling_team().getTeamName1() + "\0",print_writers);
					break;
				case Constants.ACC: 
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bowling$AllDataGrp$CardAll$Header$img_Logo*TEXTURE*IMAGE SET "
							+ Constants.ACC_FLAG + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side1$Select$Bowling$AllDataGrp$CardAll$Header$TeamNameGrp$"
							+ "txt_LastName*GEOM*TEXT SET " + inning.getBowling_team().getTeamName1() + "\0",print_writers);
					break;
				case Constants.TEST_T20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$img_Flag*TEXTURE*IMAGE SET " 
							+ Constants.TEST_T20_BADGES  + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$txt_FirstName*GEOM*TEXT SET " + 
							inning.getBowling_team().getTeamName4() + (inning.getInningNumber() == 1 ? " - 1st INNS" : inning.getInningNumber() == 2 ? 
									" - 1st INNS" : " - 2nd INNS") + " \0", print_writers);
					break;	
				case Constants.AFG_SERIES:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Header$img_Logo"
							+ "*TEXTURE*IMAGE SET " + Constants.AFG_SERIES_BADGES + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
					switch(matchAllData.getSetup().getMatchType()) {
					case "TEST":
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Header$TeamNameGrp$txt_LastName"
								+ "*GEOM*TEXT SET " + inning.getBowling_team().getTeamName4() + (inning.getInningNumber() == 1 ? " - 1st INNS" : inning.getInningNumber() == 2 ? 
										" - 1st INNS" : " - 2nd INNS") + "\0",print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Header$TeamNameGrp$txt_LastName"
								+ "*GEOM*TEXT SET " + inning.getBowling_team().getTeamName4() + (inning.getInningNumber() == 1 ? " - 1st INNS" : inning.getInningNumber() == 2 ? 
										" - 1st INNS" : " - 2nd INNS") + "\0",print_writers);
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Header$TeamNameGrp$"
								+ "txt_LastName*GEOM*TEXT SET " + inning.getBowling_team().getTeamName1() + "\0",print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Header$TeamNameGrp$"
								+ "txt_LastName*GEOM*TEXT SET " + inning.getBowling_team().getTeamName1() + "\0",print_writers);
						break;
					}
				}

				for (BowlingCard boc : inning.getBowlingCard()) {
					if (boc.getRuns() > 0 || ((boc.getOvers() * 6) + boc.getBalls()) > 0) {
						i = i + 1;
						
						switch (config.getBroadcaster().toUpperCase()) {
						case Constants.TEST_T20:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$DataGrp*FUNCTION*Grid*num_row SET " 
									+ i + " \0", print_writers);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp"
									+ "*FUNCTION*Grid*num_row SET " + i + "\0",print_writers);
							break;
						}
					}
					
					switch (config.getBroadcaster().toUpperCase()) {
					case Constants.TEST_T20:
						if(inning.getInningStatus().equalsIgnoreCase(CricketUtil.PAUSE)) {
							omo_numr = 1;
							cont_names = "$Dehighlight";
						}else {
							switch (boc.getStatus().toUpperCase()) {
							case (CricketUtil.OTHER + CricketUtil.BOWLER):
								omo_numr = 1;
								cont_names = "$Dehighlight";
								break;
							case (CricketUtil.LAST + CricketUtil.BOWLER):
								omo_numr = 1;
								cont_names = "$Dehighlight";
								break;
							case (CricketUtil.CURRENT + CricketUtil.BOWLER):
								omo_numr = 2;
								cont_names = "$Highlight";
								break;
							}
						}
						break;
					default:
						if(inning.getInningStatus().equalsIgnoreCase(CricketUtil.PAUSE)) {
							omo_numr = 0;
							cont_names = "$Dehighlight";
						}else {
							switch (boc.getStatus().toUpperCase()) {
							case (CricketUtil.OTHER + CricketUtil.BOWLER):
								omo_numr = 0;
								cont_names = "$Dehighlight";
								break;
							case (CricketUtil.LAST + CricketUtil.BOWLER):
								omo_numr = 0;
								cont_names = "$Dehighlight";
								break;
							case (CricketUtil.CURRENT + CricketUtil.BOWLER):
								omo_numr = 1;
								cont_names = "$Highlight";
								break;
							}
						}
						break;
					}
					
//					if(CricketFunctions.GetTargetData(matchAllData).getRemaningRuns() == 0 || matchAllData.getMatch().getInning().get(1).getTotalWickets() >= 10 || 
//							CricketFunctions.GetTargetData(matchAllData).getRemaningBall() == 0) {
//						omo_numr = 0;
//						cont_names = "$Dehighlight";
//					}else {
//						if(inning.getInningStatus().equalsIgnoreCase(CricketUtil.PAUSE)) {
//							omo_numr = 0;
//							cont_names = "$Dehighlight";
//						}else {
//							switch (boc.getStatus().toUpperCase()) {
//							case (CricketUtil.OTHER + CricketUtil.BOWLER):
//								omo_numr = 0;
//								cont_names = "$Dehighlight";
//								break;
//							case (CricketUtil.LAST + CricketUtil.BOWLER):
//								omo_numr = 0;
//								cont_names = "$Dehighlight";
//								break;
//							case (CricketUtil.CURRENT + CricketUtil.BOWLER):
//								omo_numr = 1;
//								cont_names = "$Highlight";
//								break;
//							}
//						}
//					}
					
					rows_id = rows_id + 1;

					switch (config.getBroadcaster().toUpperCase()) {
					case Constants.BAN_AFG_SERIES: case Constants.WCL:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + rows_id + 
								"$RowAnimation$Select" + cont_names + "$img_Base2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_BASE2 + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row" + rows_id + 
								"$RowAnimation$Select" + cont_names + "$img_Text2*TEXTURE*IMAGE SET " + Constants.BAN_AFG_SERIES_TEXT2 + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
						break;
					case Constants.PAK_U19:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bating$AllDataGrp$CardAll$Data$DataGrp$Row" + rows_id + 
								"$RowAnimation$Select" + cont_names + "$img_Base2*TEXTURE*IMAGE SET " + Constants.PAK_U19_BASE2 + inning.getBowling_team().getTeamBadge() + "\0",print_writers);
						break;	
						
					}
					
					switch (config.getBroadcaster().toUpperCase()) {
					case Constants.TEST_T20:
						
						if(cont_names.equalsIgnoreCase("$Dehighlight")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + rows_id + cont_names
									+ "$Name_Grp$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 + (IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + rows_id + cont_names
									+ "$img_Text1*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE1 + (IndexController.whichBase.equalsIgnoreCase("Day") ? "Night" : "Day") + "\0",print_writers);
							
						}else if(cont_names.equalsIgnoreCase("$Highlight")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + rows_id + cont_names
									+ "$Base$img_Base2*TEXTURE*IMAGE SET " + Constants.TEST_T20_BASE2 + IndexController.whichBase + "\0",print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + rows_id + cont_names
									+ "$Name_Grp$img_Text2*TEXTURE*IMAGE SET " + Constants.TEST_T20_TEXT2 + IndexController.whichBase + "\0",print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + rows_id + cont_names
									+ "$imgText2*TEXTURE*IMAGE SET " + Constants.TEST_T20_TEXT2 + IndexController.whichBase + "\0",print_writers);
						}
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row"+rows_id+"$select_BallRowType"
								+ "*FUNCTION*Omo*vis_con SET " + omo_numr + " \0", print_writers);

						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + rows_id + cont_names 
									+ "$txt_BowlerName*GEOM*TEXT SET " + boc.getPlayer().getTicker_name() + " \0", print_writers);
									
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide 
								+ "$Bowling$Row" + rows_id + cont_names + "$txt_Overs*GEOM*TEXT SET " + CricketFunctions.OverBalls(boc.getOvers(), boc.getBalls()) + " \0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide 
								+ "$Bowling$Row" + rows_id + cont_names + "$txt_Figures*GEOM*TEXT SET " + boc.getWickets() + "-" + boc.getRuns() + " \0", print_writers);
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$Row"
								+ rows_id + "*ACTIVE SET 1 \0",print_writers);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row"
								+ rows_id + "$RowAnimation$Select*FUNCTION*Omo*vis_con SET " + omo_numr + " \0",print_writers);

						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row"
								+ rows_id + "$RowAnimation$Select" + cont_names + "$txt_PlayerName*GEOM*TEXT SET " + boc.getPlayer().getTicker_name() + "\0",print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row"
								+ rows_id + "$RowAnimation$Select" + cont_names + "$txt_Data1*GEOM*TEXT SET " + boc.getWickets() + "-" + boc.getRuns() + "\0",print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Mini$Side" + WhichSide + "$Select$Bowling$AllDataGrp$CardAll$Data$DataGrp$Row"
								+ rows_id + "$RowAnimation$Select" + cont_names + "$txt_Data2*GEOM*TEXT SET " + CricketFunctions.OverBalls(boc.getOvers(), boc.getBalls()) + "\0",print_writers);
						break;
					}
				}
				break;	
			}
			break;
		case Constants.TRI_SERIES:  case Constants.MT20: case Constants.TG20: case Constants.APLT20:
			String logoPath, base1Path, base2Path,text1Path,text2Path;
			if (config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES)) {
			    logoPath = Constants.TRI_SERIES_LOGO;
			    base1Path = Constants.TRI_SERIES_BASE1;
			    base2Path = Constants.TRI_SERIES_BASE2;
			    text1Path = Constants.TRI_SERIES_TEXT1;
			    text2Path = Constants.TRI_SERIES_TEXT2;
			} else if (config.getBroadcaster().equalsIgnoreCase(Constants.TG20) || 
					config.getBroadcaster().equalsIgnoreCase(Constants.APLT20)) {
			    logoPath = Constants.TG20_LOGO;
			    base1Path = Constants.TG20_BASE1;
			    base2Path = Constants.TG20_BASE2;
			    text1Path = Constants.TG20_TEXT1;
			    text2Path = Constants.TG20_TEXT2;
			} else {
			    logoPath = Constants.MT20_LOGO;
			    base1Path = Constants.MT20_BASE1;
			    base2Path = Constants.MT20_BASE2;
			    text1Path = Constants.MT20_TEXT1;
			    text2Path = Constants.MT20_TEXT2;
			}
			switch(whatToProcess) {
			case "Shift_F1":
				int battingSize=0;
				cont_name = "";
				omo_num = 0;
				rowId = 0;
				
				switch(config.getBroadcaster()) {
				case Constants.TRI_SERIES:  case Constants.MT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$TeamColors$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$TeamColors$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$AllDataGrp$TeamNameGrp$headerBnd$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$AllDataGrp$TeamNameGrp$HeaderText$img_Text2*TEXTURE*IMAGE SET " 
							+ text2Path + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
					break;
				}
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$AllDataGrp$TeamNameGrp$img_Flag$img_Base02*TEXTURE*IMAGE SET " 
						+ base2Path + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$AllDataGrp$TeamNameGrp$img_Flag$img_Base01*TEXTURE*IMAGE SET " 
						+ base1Path + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$img_Flag*TEXTURE*IMAGE SET " 
						+ logoPath + inning.getBatting_team().getTeamBadge() + " \0", print_writers);
				
				switch(config.getBroadcaster()) {
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$AllDataGrp$Header$Name$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_4, multilanguagedata, inning.getBatting_team().getTeamName1(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$AllDataGrp$Header$Name$English$"
							+ "txt_FirstName*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$txt_FirstName*GEOM*TEXT SET " + 
							(config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES)?inning.getBatting_team().getTeamName3():inning.getBatting_team().getTeamName3()) 
							+ " \0", print_writers);
					break;
				}
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "*FUNCTION*Omo*vis_con SET 1 \0", print_writers);
				for(int i=1; i<=inning.getBattingCard().size(); i++) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + i + "*ACTIVE SET 1 \0", print_writers);	
				}
				
				Collections.sort(inning.getBattingCard());
				
				for (BattingCard bc : inning.getBattingCard()) {
					
					rowId = rowId + 1;
					
					switch (bc.getStatus().toUpperCase()) {
						case CricketUtil.OUT:
							omo_num = 1;
							cont_name = "$Out$Out";
							battingSize = battingSize + 1;
							break;
						case CricketUtil.NOT_OUT:
							omo_num = 2;
							cont_name = "$NotOut";
							battingSize = battingSize + 1;
							break;
						case CricketUtil.STILL_TO_BAT:
							if(bc.getHowOut() != null) {
								if(bc.getHowOut().equalsIgnoreCase(CricketUtil.RETIRED_HURT) || 
										bc.getHowOut().equalsIgnoreCase(CricketUtil.CONCUSSED)) {
									omo_num = 1;
									cont_name = "$Out$Out";
									battingSize = battingSize + 1;
								}
							}
							break;	
						}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$DataGrp"
							+ "*FUNCTION*Grid*num_row SET " + battingSize + " \0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + rowId 
							+ "$select_RowType*FUNCTION*Omo*vis_con SET " + String.valueOf(omo_num) + " \0", print_writers);
					
					switch(config.getBroadcaster()) {
					case Constants.TG20: case Constants.APLT20:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide 
								+ "$Batting$DataGrp$Row" + rowId + cont_name + "$select_Impact*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						String impactType = CricketFunctions.checkBatAndBallImpactInOutPlayer(matchAllData.getEventFile().getEvents(), bc.getPlayerId());
						if (!impactType.isEmpty()) {
							switch(impactType) {
							case "IMP_IN": case "CON_IN":
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide 
										+ "$Batting$DataGrp$Row" + rowId + cont_name + "$select_Impact*FUNCTION*Omo*vis_con SET 2\0", print_writers);
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide 
										+ "$Batting$DataGrp$Row" + rowId + cont_name + "$ImpactAll$Impact$txt_Name*GEOM*TEXT SET " + impactType.replace("_IN", "") 
										+ "\0", print_writers);
								break;
							case "IMP_OUT": case "CON_OUT":
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide 
										+ "$Batting$DataGrp$Row" + rowId + cont_name + "$select_Impact*FUNCTION*Omo*vis_con SET 1\0", print_writers);
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide 
										+ "$Batting$DataGrp$Row" + rowId + cont_name + "$ImpactAll$Sub$txt_Name*GEOM*TEXT SET " + 
										(impactType.equalsIgnoreCase("IMP_OUT") ? "SUB" : "CON") + "\0", print_writers);
								break;
							}
						}
						
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$DataGrp$Row" + rowId + cont_name + 
								"$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, bc.getPlayer().getTicker_name(), 
								"", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$DataGrp$Row" + rowId + cont_name + 
								"$English$txt_BatterName*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + rowId + cont_name + 
								"$txt_BatterName*GEOM*TEXT SET " + bc.getPlayer().getTicker_name() + " \0", print_writers);
						break;
					}
					
					String Out_not = "";
					if(bc.getStatus().toUpperCase().equalsIgnoreCase(CricketUtil.NOT_OUT)) {
						
						Out_not = "*";
					}else if(bc.getStatus().toUpperCase().equalsIgnoreCase(CricketUtil.OUT) || 
							bc.getStatus().toUpperCase().equalsIgnoreCase(CricketUtil.STILL_TO_BAT)) {
						
						Out_not = "";
						if(bc.getHowOut() != null) {
							if(bc.getHowOut().equalsIgnoreCase(CricketUtil.RETIRED_HURT)) {
								Out_not = "*";
							}
						}
					}
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + rowId + cont_name + 
							"$txt_Runs*GEOM*TEXT SET " + bc.getRuns() + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + rowId + cont_name + 
							"$txt_NotOutStar*GEOM*TEXT SET " + Out_not + "\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + rowId + cont_name + 
							"$txt_Balls*GEOM*TEXT SET " + bc.getBalls() + "\0", print_writers);
				}
				
				break;
			case "Alt_F1":
				int omo_num = 0, row_id = 0;
				boolean playerFound = false;
			
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$img_Flag*TEXTURE*IMAGE SET " 
						+ logoPath  + team.getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$AllDataGrp$TeamNameGrp$img_Flag"
						+ "$img_Base02*TEXTURE*IMAGE SET " + base2Path + team.getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$AllDataGrp$TeamNameGrp$img_Flag"
						+ "$img_Base01*TEXTURE*IMAGE SET " + base1Path + team.getTeamBadge() + " \0", print_writers);
				
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$AllDataGrp$Header$Name$"
						+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.FULLNAME, multilanguagedata, player.getFull_name(), 
						"", null, 0, foreignLanguageDataList);
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$AllDataGrp$Header$Name$English$"
						+ "txt_FirstName*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "*FUNCTION*Omo*vis_con SET 1 \0", print_writers);
				
				processedMatches = new HashSet<>();
				playerMatchData = new HashMap<>();

				// FIRST PASS
				for(HeadToHeadPlayer h2h : headToHead) {
					if(h2h.getTeam() == null || h2h.getOpponentTeam() == null)
						continue;
					if(!h2h.getTeam().getTeamName4().equalsIgnoreCase(team.getTeamName4()))
						continue;
					String matchName = h2h.getMatchFileName();

					// STORE PLAYER DATA
					if(h2h.getPlayerId() == player.getPlayerId()) {
						playerMatchData.put(matchName, h2h);
					}
				}

				// SECOND PASS
				for(HeadToHeadPlayer h2h : headToHead) {
					if(h2h.getTeam() == null || h2h.getOpponentTeam() == null)
						continue;
					if(!h2h.getTeam().getTeamName4().equalsIgnoreCase(team.getTeamName4()))
						continue;
					String matchName = h2h.getMatchFileName();

					// AVOID DUPLICATE MATCH ROWS
					if(processedMatches.contains(matchName))
						continue;
					processedMatches.add(matchName);
					row_id++;
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$DataGrp"
							+ "*FUNCTION*Grid*num_row SET " + row_id + " \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$minis$Side" + WhichSide + "$Batting$Row" 
							+ row_id + "*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" 
							+ row_id + "$select_RowType*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide + "$Batting$DataGrp$Row" 
							+ row_id + "$Out$Out$select_Impact*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$DataGrp$Row" 
							+ row_id + "$Out$Out$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,"v",
						    "", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata,
							h2h.getOpponentTeam().getTeamName1().trim().toUpperCase(),"", null, 2,foreignLanguageDataList);
					if(h2h.getMatchFileName().contains("ELIMINATOR")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", ELM","", null, 3,foreignLanguageDataList);
					}else if(h2h.getMatchFileName().contains("QUALIFIER 1")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", QF 1","", null, 3,foreignLanguageDataList);
					}else if(h2h.getMatchFileName().contains("QUALIFIER 2")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", QF 2","", null, 3,foreignLanguageDataList);
					}else if(h2h.getMatchFileName().contains("SEMI-FINAL 1")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", SF 1","", null, 3,foreignLanguageDataList);
					}else if(h2h.getMatchFileName().contains("SEMI-FINAL 2")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", SF 2","", null, 3,foreignLanguageDataList);
					}else if(h2h.getMatchFileName().contains("FINAL")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", FINAL","", null, 3,foreignLanguageDataList);
					}else {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", " + getMatchCode(h2h.getMatchFileName().replace(".json", "")),"", null, 3,foreignLanguageDataList);
					}

					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
							"$Out$Out$English$txt_BatterName*GEOM*TEXT SET ",config, Constants.BCCI, print_writers, foreignLanguageData);

					// PLAYER PLAYED
					if(playerMatchData.containsKey(matchName)) {
						HeadToHeadPlayer ply = playerMatchData.get(matchName);
						
						if(ply.getInningStarted().contains("Y")) {
							// NOT OUT
							if(ply.getDismissed().contains("N")) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
										"$Out$txt_NotOutStar*GEOM*TEXT SET " + "*" + "\0", print_writers);
							}else if(ply.getDismissed().contains("Y")) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
										"$Out$txt_NotOutStar*GEOM*TEXT SET \0", print_writers);
							}
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
									"$Out$txt_Runs*GEOM*TEXT SET " + ply.getRuns() + "\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
									"$Out$txt_Balls*GEOM*TEXT SET " + ply.getBallsFaced() + "\0", print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
									"$Out$txt_Balls*GEOM*TEXT SET \0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
									"$Out$txt_NotOutStar*GEOM*TEXT SET \0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
									"$Out$txt_Runs*GEOM*TEXT SET DNB\0", print_writers);
						}
					}
					// PLAYER DID NOT PLAY
					else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
								"$Out$txt_Balls*GEOM*TEXT SET \0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
								"$Out$txt_NotOutStar*GEOM*TEXT SET \0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
								"$Out$txt_Runs*GEOM*TEXT SET DNP\0", print_writers);
					}
				}
				
				for(BattingCard bc : inning.getBattingCard()) {
					if(bc.getPlayerId() == player.getPlayerId()) {
						row_id++;
						playerFound = true;
						if(bc.getStatus().equalsIgnoreCase(CricketUtil.STILL_TO_BAT)) {
							
//							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide 
//									+ "$Batting$Row" + row_id + "$select_RowType$Players_Highlight$In_Out*FUNCTION*Omo*vis_con SET 0\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$DataGrp"
									+ "*FUNCTION*Grid*num_row SET " + row_id + " \0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
									"*ACTIVE SET 1\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
									"$select_RowType*FUNCTION*Omo*vis_con SET 2\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide + "$Batting$DataGrp$Row" 
									+ row_id + "$Out$NotOut$select_Impact*FUNCTION*Omo*vis_con SET 0\0", print_writers);
							
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$DataGrp$Row" + row_id + 
									"$NotOut$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,"v",
								    "", null, 1,foreignLanguageDataList);
	    					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata,
	    							inning.getBowling_team().getTeamName1().trim().toUpperCase(),"", null, 2,foreignLanguageDataList);
	    					
	    					if(matchAllData.getSetup().getMatchIdent().contains("ELIMINATOR")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", ELM","", null, 3,foreignLanguageDataList);
	    					}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 1")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", QF 1","", null, 3,foreignLanguageDataList);
	    					}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 2")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", QF 2","", null, 3,foreignLanguageDataList);
	    					}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 1")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", SF 1","", null, 3,foreignLanguageDataList);
	    					}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 2")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", SF 2","", null, 3,foreignLanguageDataList);
	    					}else if(matchAllData.getSetup().getMatchIdent().contains("FINAL")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", FINAL","", null, 3,foreignLanguageDataList);
	    					}else {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", " + getMatchCode(matchAllData.getSetup().getMatchIdent()),"", null, 3,foreignLanguageDataList);
	    					}
		
							foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
							
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide 
									+ "$Batting$Row" + row_id + "$NotOut$English$txt_BatterName*GEOM*TEXT SET ",config, Constants.BCCI, print_writers, foreignLanguageData);
							
//							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide 
//									+ "$Batting$Row" + row_id + "$NotOut$txt_Name*GEOM*TEXT SET v " + inning.getBowling_team().getTeamName3() + " \0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
									"$NotOut$txt_Balls*GEOM*TEXT SET \0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
									"$NotOut$txt_NotOutStar*GEOM*TEXT SET \0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
									"$NotOut$txt_Runs*GEOM*TEXT SET DNB\0", print_writers);
							
						}else {
//							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide 
//									+ "$Batting$Row" + row_id + "$select_RowType$Players_Highlight$In_Out*FUNCTION*Omo*vis_con SET 0\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$DataGrp"
									+ "*FUNCTION*Grid*num_row SET " + row_id + " \0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
									"*ACTIVE SET 1\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
									"$select_RowType*FUNCTION*Omo*vis_con SET 2\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide + "$Batting$DataGrp$Row" 
									+ row_id + "$Out$NotOut$select_Impact*FUNCTION*Omo*vis_con SET 0\0", print_writers);
							
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$DataGrp$Row" + row_id + 
									"$NotOut$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,"v",
								    "", null, 1,foreignLanguageDataList);
	    					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata, 
	    							inning.getBowling_team().getTeamName1().trim().toUpperCase(),"", null, 2,foreignLanguageDataList);
	    					
	    					if(matchAllData.getSetup().getMatchIdent().contains("ELIMINATOR")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", ELM","", null, 3,foreignLanguageDataList);
	    					}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 1")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", QF 1","", null, 3,foreignLanguageDataList);
	    					}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 2")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", QF 2","", null, 3,foreignLanguageDataList);
	    					}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 1")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", SF 1","", null, 3,foreignLanguageDataList);
	    					}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 2")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", SF 2","", null, 3,foreignLanguageDataList);
	    					}else if(matchAllData.getSetup().getMatchIdent().contains("FINAL")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", FINAL","", null, 3,foreignLanguageDataList);
	    					}else {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", " + getMatchCode(matchAllData.getSetup().getMatchIdent()),"", null, 3,foreignLanguageDataList);
	    					}
		
							foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
							
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide 
									+ "$Batting$Row" + row_id + "$NotOut$English$txt_BatterName*GEOM*TEXT SET ",config, Constants.BCCI, print_writers, foreignLanguageData);
							
//							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide 
//									+ "$Batting$Row" + row_id + "$NotOut$txt_Name*GEOM*TEXT SET v " + inning.getBowling_team().getTeamName3() + " \0", print_writers);
							
							if(bc.getStatus().equalsIgnoreCase(CricketUtil.OUT)) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
										"$NotOut$txt_NotOutStar*GEOM*TEXT SET \0", print_writers);
							}else {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
										"$NotOut$txt_NotOutStar*GEOM*TEXT SET *\0", print_writers);
							}
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
									"$NotOut$txt_Runs*GEOM*TEXT SET " + bc.getRuns() + "\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
									"$NotOut$txt_Balls*GEOM*TEXT SET " + bc.getBalls() + "\0", print_writers);
						}
					}
				}
				if(!playerFound) {
					row_id++;

//					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide 
//							+ "$Batting$Row" + row_id + "$select_RowType$Players_Highlight$In_Out*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$DataGrp"
							+ "*FUNCTION*Grid*num_row SET " + row_id + " \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
							"*ACTIVE SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
							"$select_RowType*FUNCTION*Omo*vis_con SET 2\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide + "$Batting$DataGrp$Row" 
							+ row_id + "$Out$NotOut$select_Impact*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$DataGrp$Row" + row_id + 
							"$NotOut$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,"v","", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata, 
							inning.getBowling_team().getTeamName1().trim().toUpperCase(),"", null, 2,foreignLanguageDataList);
					
					if(matchAllData.getSetup().getMatchIdent().contains("ELIMINATOR")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", ELM","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 1")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", QF 1","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 2")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", QF 2","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 1")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", SF 1","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 2")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", SF 2","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("FINAL")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", FINAL","", null, 3,foreignLanguageDataList);
					}else {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", " + getMatchCode(matchAllData.getSetup().getMatchIdent()),"", null, 3,foreignLanguageDataList);
					}

					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
							"$NotOut$English$txt_BatterName*GEOM*TEXT SET ",config, Constants.BCCI, print_writers, foreignLanguageData);
					
//					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$miMinisnis$Side" + WhichSide 
//							+ "$Batting$Row" + row_id + "$NotOut$txt_Name*GEOM*TEXT SET v " + inning.getBowling_team().getTeamName3() + " \0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
							"$NotOut$txt_Balls*GEOM*TEXT SET \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
							"$NotOut$txt_NotOutStar*GEOM*TEXT SET \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Batting$Row" + row_id + 
							"$NotOut$txt_Runs*GEOM*TEXT SET DNP\0", print_writers);
					
				}
				break;	
			case "Shift_F2":
				int bowling_size = 0;
				rowId = 0;
				
				cont_name = "";
				omo_num = 0;
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "*FUNCTION*Omo*vis_con SET 0 \0", print_writers);
				
				switch(config.getBroadcaster()) {
				case Constants.TRI_SERIES:  case Constants.MT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$TeamColors$img_Base1*TEXTURE*IMAGE SET " 
							+ base1Path + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$TeamColors$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path  + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDataGrp$TeamNameGrp$headerBnd$img_Base2*TEXTURE*IMAGE SET " 
							+ base2Path + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDataGrp$TeamNameGrp$HeaderText$img_Text2*TEXTURE*IMAGE SET " 
							+ text2Path + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Header$headerBnd$img_Header"
							+ "*TEXTURE*IMAGE SET IMAGE*/Default/Essentials/Textures/Color02\0", print_writers);
					for(int i=1;i<=14;i++) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$DataGrp$Row" + i + "$Players_Highlight$"
								+ "img_Highlight*TEXTURE*IMAGE SET IMAGE*/Default/Essentials/Textures/Color01\0", print_writers);
					}
					break;
				}
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDataGrp$TeamNameGrp$img_Flag$img_Base02*TEXTURE*IMAGE SET " 
						+ base2Path + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDataGrp$TeamNameGrp$img_Flag$img_Base01*TEXTURE*IMAGE SET " 
						+ base1Path + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$img_Flag*TEXTURE*IMAGE SET " 
						+ logoPath  + inning.getBowling_team().getTeamBadge() + " \0", print_writers);
				
				switch(config.getBroadcaster()) {
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDataGrp$Header$Name$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_4, multilanguagedata, inning.getBowling_team().getTeamName1(), 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDataGrp$Header$Name$English$"
							+ "txt_FirstName*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$txt_FirstName*GEOM*TEXT SET " + 
							(config.getBroadcaster().equalsIgnoreCase(Constants.TRI_SERIES)?inning.getBowling_team().getTeamName3():inning.getBowling_team().getTeamName3())  
							+ " \0", print_writers);
					break;
				}
				
				for(int i=1; i<=inning.getBowlingCard().size(); i++) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row"+(i)+"*ACTIVE SET 1 \0", print_writers);
				}
				
				for (BowlingCard boc : inning.getBowlingCard()) {
					if(boc.getRuns() > 0 || ((boc.getOvers()*6)+boc.getBalls()) > 0) {
						bowling_size=bowling_size + 1;
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$DataGrp*FUNCTION*Grid*num_row SET " 
								+ bowling_size + " \0", print_writers);
					}
					
					if(inning.getInningStatus().equalsIgnoreCase(CricketUtil.PAUSE)) {
						omo_num = 1;
						cont_name = "$Dehighlight";
					}else {
						switch (boc.getStatus().toUpperCase()) {
						case (CricketUtil.OTHER + CricketUtil.BOWLER):
							omo_num = 1;
							cont_name = "$Dehighlight";
							break;
						case (CricketUtil.LAST + CricketUtil.BOWLER):
							omo_num = 1;
							cont_name = "$Dehighlight";
							break;
						case (CricketUtil.CURRENT + CricketUtil.BOWLER):
							omo_num = 2;
							cont_name = "$select_BallRowType$Highlight";
							break;
						}
					}
					
					rowId = rowId + 1;
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row"+rowId+"$select_BallRowType"
							+ "*FUNCTION*Omo*vis_con SET " + String.valueOf(omo_num) + " \0", print_writers);
					switch(config.getBroadcaster()) {
					case Constants.TG20: case Constants.APLT20:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide + "$Bowling$DataGrp$Row" 
								+ rowId + cont_name + "$select_Impact*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						String impactType = CricketFunctions.checkBatAndBallImpactInOutPlayer(matchAllData.getEventFile().getEvents(), boc.getPlayerId());
						if (!impactType.isEmpty()) {
							switch(impactType) {
							case "IMP_IN": case "CON_IN":
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide + "$Bowling$DataGrp$Row" 
										+ rowId + cont_name + "$select_Impact*FUNCTION*Omo*vis_con SET 2\0", print_writers);
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide + "$Bowling$DataGrp$Row" 
										+ rowId + cont_name + "$ImpactAll$Impact$txt_Name*GEOM*TEXT SET " + impactType.replace("_IN", "") + "\0", print_writers);
								break;
							case "IMP_OUT": case "CON_OUT":
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide + "$Bowling$DataGrp$Row" 
										+ rowId + cont_name + "$select_Impact*FUNCTION*Omo*vis_con SET 1\0", print_writers);
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide + "$Bowling$DataGrp$Row" 
										+ rowId + cont_name + "$ImpactAll$Sub$txt_Name*GEOM*TEXT SET " + (impactType.equalsIgnoreCase("IMP_OUT") ? "SUB" : "CON") + "\0", print_writers);
								break;
							}
						}
						
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$DataGrp$Row" + rowId + cont_name + 
								"$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
						foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, boc.getPlayer().getTicker_name(), 
								"", null, 0, foreignLanguageDataList);
						CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$DataGrp$Row" + rowId + cont_name + 
								"$English$txt_BowlerName*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
						break;
					default:
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + rowId + cont_name 
								+ "$txt_BowlerName*GEOM*TEXT SET " + boc.getPlayer().getTicker_name() + " \0", print_writers);
						break;
					}
					
					
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide 
							+ "$Bowling$Row" + rowId + cont_name + "$txt_Overs*GEOM*TEXT SET " + CricketFunctions.OverBalls(boc.getOvers(),boc.getBalls()) + " \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide 
							+ "$Bowling$Row" + rowId + cont_name + "$txt_Figures*GEOM*TEXT SET " + boc.getWickets() + "-" + boc.getRuns() + " \0", print_writers);
				}
				break;
				
			case "Alt_F2":
				int row_no = 0;
				rowId = 0;
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "*FUNCTION*Omo*vis_con SET 0 \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$img_Flag*TEXTURE*IMAGE SET " 
						+ logoPath  + team.getTeamBadge() + " \0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDataGrp$TeamNameGrp$img_Flag$img_Base02*TEXTURE*IMAGE SET " 
						+ base2Path + team.getTeamBadge() + " \0", print_writers);
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDataGrp$TeamNameGrp$img_Flag$img_Base01*TEXTURE*IMAGE SET " 
						+ base1Path + team.getTeamBadge() + " \0", print_writers);
				
//				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDataGrp$TeamNameGrp$headerBnd$img_Base2*TEXTURE*IMAGE SET " 
//						+ base2Path + "EVENT" + " \0", print_writers);
//				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDataGrp$TeamNameGrp$HeaderText$img_Text2*TEXTURE*IMAGE SET " 
//						+ text2Path + "EVENT" + " \0", print_writers);
				
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Header$headerBnd$img_Header"
						+ "*TEXTURE*IMAGE SET IMAGE*/Default/Essentials/Textures/Color02\0", print_writers);
				for(int i=1;i<=14;i++) {
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$DataGrp$Row" + i + "$Players_Highlight$"
							+ "img_Highlight*TEXTURE*IMAGE SET IMAGE*/Default/Essentials/Textures/Color01\0", print_writers);
				}
				
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDataGrp$Header$Name$"
						+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.FULLNAME, multilanguagedata, player.getFull_name(), 
						"", null, 0, foreignLanguageDataList);
				CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$AllDataGrp$Header$Name$English$"
						+ "txt_FirstName*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
				
				processedMatches = new HashSet<>();
				playerMatchData = new HashMap<>();
				
				// FIRST PASS
				for(HeadToHeadPlayer h2h : headToHead) {
					if(h2h.getTeam() == null || h2h.getOpponentTeam() == null)
						continue;
					if(!h2h.getTeam().getTeamName4().equalsIgnoreCase(team.getTeamName4()))
						continue;
					if(h2h.getPlayerId() == player.getPlayerId()) {
						playerMatchData.put(h2h.getMatchFileName(), h2h);
					}
				}
				
				// SECOND PASS
				for(HeadToHeadPlayer h2h : headToHead) {
					if(h2h.getTeam() == null || h2h.getOpponentTeam() == null)
						continue;
					if(!h2h.getTeam().getTeamName4().equalsIgnoreCase(team.getTeamName4()))
						continue;
					String matchFile = h2h.getMatchFileName();
					// AVOID DUPLICATE MATCH ROWS
					if(processedMatches.contains(matchFile))
						continue;
					processedMatches.add(matchFile);
					row_no++;

//					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$minis$Side" + WhichSide 
//							+ "$Bowling$Row" + row_no + "$select_BallRowType$Players_Dehighlight$In_Out*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$DataGrp*FUNCTION*Grid*num_row SET " 
							+ row_no + " \0", print_writers);
					
//					print_writer.println("-1 RENDERER*TREE*$Main$Select$MiniBatting_Bwling$Mini$Bowling$AllDataGrp$CardAll$Data$Data$DataGrp$Row"
//									+ row_no + "$RowAnimation$Select_Star*FUNCTION*Omo*vis_con SET 0 \0");
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + row_no + 
							"$select_BallRowType*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide + "$Bowling$DataGrp$Row" 
							+ row_no + "$Dehighlight$select_Impact*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$DataGrp$Row" + row_no + 
							"$Dehighlight$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,"v",
						    "", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata,
							h2h.getOpponentTeam().getTeamName1().trim().toUpperCase(),"", null, 2,foreignLanguageDataList);
					
					if(h2h.getMatchFileName().contains("ELIMINATOR")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", ELM","", null, 3,foreignLanguageDataList);
					}else if(h2h.getMatchFileName().contains("QUALIFIER 1")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", QF 1","", null, 3,foreignLanguageDataList);
					}else if(h2h.getMatchFileName().contains("QUALIFIER 2")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", QF 2","", null, 3,foreignLanguageDataList);
					}else if(h2h.getMatchFileName().contains("SEMI-FINAL 1")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", SF 1","", null, 3,foreignLanguageDataList);
					}else if(h2h.getMatchFileName().contains("SEMI-FINAL 2")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", SF 2","", null, 3,foreignLanguageDataList);
					}else if(h2h.getMatchFileName().contains("FINAL")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", FINAL","", null, 3,foreignLanguageDataList);
					}else {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", " + getMatchCode(h2h.getMatchFileName().replace(".json", "")),"", null, 3,foreignLanguageDataList);
					}

					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + row_no + 
							"$Dehighlight$English$txt_BowlerName*GEOM*TEXT SET ",config, Constants.BCCI, print_writers, foreignLanguageData);

					// PLAYER PLAYED
					if(playerMatchData.containsKey(matchFile)) {
						HeadToHeadPlayer ply = playerMatchData.get(matchFile);
						// DID NOT BOWL
						if(ply.getBallsBowled() == 0) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + row_no + 
									"$Dehighlight$txt_Overs*GEOM*TEXT SET \0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + row_no + 
									"$Dehighlight$txt_Figures*GEOM*TEXT SET DNB\0", print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + row_no + 
									"$Dehighlight$txt_Figures*GEOM*TEXT SET " + ply.getWickets() + "-" + ply.getRunsConceded() + "\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + row_no + 
									"$Dehighlight$txt_Overs*GEOM*TEXT SET " + CricketFunctions.OverBalls(0, ply.getBallsBowled()) + "\0", print_writers);
						}
					}
					// PLAYER DID NOT PLAY
					else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + row_no + 
								"$Dehighlight$txt_Overs*GEOM*TEXT SET \0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + row_no + 
								"$Dehighlight$txt_Figures*GEOM*TEXT SET DNP\0", print_writers);
					}
				}
				
				boolean playerIsInBoc = false;
				if(inning.getBowlingCard() != null) {
					for(BowlingCard boc : inning.getBowlingCard()) {
						if(boc.getPlayerId() == player.getPlayerId()) {
							playerIsInBoc = true;
							row_no++;
							
//							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide 
//									+ "$Bowling$Row" + row_no + "$select_BallRowType$Players_Highlight$In_Out*FUNCTION*Omo*vis_con SET 0\0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$DataGrp"
									+ "*FUNCTION*Grid*num_row SET " + row_no + " \0", print_writers);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + row_no + 
									"$select_BallRowType*FUNCTION*Omo*vis_con SET 2\0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide + "$Bowling$DataGrp$Row" 
									+ row_no + "$Highlight$select_Impact*FUNCTION*Omo*vis_con SET 0\0", print_writers);
							
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$DataGrp$Row" + row_no + 
									"$Highlight$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,"v",
								    "", null, 1,foreignLanguageDataList);
	    					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata,
	    							inning.getBatting_team().getTeamName1().trim().toUpperCase(),"", null, 2,foreignLanguageDataList);
	    					
	    					if(matchAllData.getSetup().getMatchIdent().contains("ELIMINATOR")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", ELM","", null, 3,foreignLanguageDataList);
	    					}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 1")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", QF 1","", null, 3,foreignLanguageDataList);
	    					}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 2")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", QF 2","", null, 3,foreignLanguageDataList);
	    					}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 1")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", SF 1","", null, 3,foreignLanguageDataList);
	    					}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 2")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", SF 2","", null, 3,foreignLanguageDataList);
	    					}else if(matchAllData.getSetup().getMatchIdent().contains("FINAL")) {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", FINAL","", null, 3,foreignLanguageDataList);
	    					}else {
	    						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
	    								", " + getMatchCode(matchAllData.getSetup().getMatchIdent()),"", null, 3,foreignLanguageDataList);
	    					}

							foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
							
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + row_no + 
									"$Highlight$English$txt_BowlerName*GEOM*TEXT SET ",config, Constants.BCCI, print_writers, foreignLanguageData);
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + row_no + 
									"$Highlight$txt_Overs*GEOM*TEXT SET " + CricketFunctions.OverBalls(boc.getOvers(), boc.getBalls()) + " \0", print_writers);
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + row_no + 
									"$Highlight$txt_Figures*GEOM*TEXT SET " + boc.getWickets()+"-"+ boc.getRuns() + "\0", print_writers);
							
							break;
						}else {
							playerIsInBoc = false;
						}
					}
				}
				
				if(!playerIsInBoc) {
					row_no++;
//					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide 
//							+ "$Bowling$Row" + row_no + "$select_BallRowType$Players_Highlight$In_Out*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide 
							+ "$Bowling$DataGrp*FUNCTION*Grid*num_row SET " + row_no + " \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide 
							+ "$Bowling$Row" + row_no + "$select_BallRowType*FUNCTION*Omo*vis_con SET 2\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$MiniBatting_Bwling$Side" + WhichSide + "$Bowling$DataGrp$Row" 
							+ row_no + "$Highlight$select_Impact*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$DataGrp$Row" + row_no + 
							"$Highlight$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,"v",
						    "", null, 1,foreignLanguageDataList);
					foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_3, multilanguagedata,
							inning.getBatting_team().getTeamName1().trim().toUpperCase(),"", null, 2,foreignLanguageDataList);
					
					if(matchAllData.getSetup().getMatchIdent().contains("ELIMINATOR")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", ELM","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 1")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", QF 1","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("QUALIFIER 2")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", QF 2","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 1")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", SF 1","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("SEMI-FINAL 2")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", SF 2","", null, 3,foreignLanguageDataList);
					}else if(matchAllData.getSetup().getMatchIdent().contains("FINAL")) {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", FINAL","", null, 3,foreignLanguageDataList);
					}else {
						foreignLanguageDataList = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata,
								", " + getMatchCode(matchAllData.getSetup().getMatchIdent()),"", null, 3,foreignLanguageDataList);
					}

					foreignLanguageData.add(CricketFunctions.MergeForeignLanguageDataListToSingleObject(foreignLanguageDataList));
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + row_no + 
							"$Highlight$English$txt_BowlerName*GEOM*TEXT SET ",config, Constants.BCCI, print_writers, foreignLanguageData);
					
//					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide 
//							+ "$Bowling$Row" + row_no + "$Highlight$txt_Name*GEOM*TEXT SET v " + inning.getBatting_team().getTeamName3() + " \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + row_no + 
							"$Highlight$txt_Overs*GEOM*TEXT SET \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + row_no + 
							"$Highlight$txt_Figures*GEOM*TEXT SET DNP\0", print_writers);
					
					List<Player> plyrs = (matchAllData.getSetup().getHomeTeamId() == team.getTeamId() ? matchAllData.getSetup().getHomeSquad() : 
						matchAllData.getSetup().getAwaySquad());
					for(Player plyr : plyrs) {
						if(plyr.getPlayerId() == player.getPlayerId()) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$Bowling$Row" + row_no + 
									"$Highlight$fig_Runs*GEOM*TEXT SET DNB\0", print_writers);
							break;
						}
					}
				}
				break;	
			case "Alt_F7":
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "*FUNCTION*Omo*vis_con SET 2\0", print_writers);
				switch(config.getBroadcaster()) {
				case Constants.TG20: case Constants.APLT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$AllDataGrp$DataGrp"
							+ "*FUNCTION*Grid*num_row SET 9\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow1" + 
							"$Select_Row_Type*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$img_Flag*TEXTURE*IMAGE SET " 
							+ logoPath  + "EVENT \0", print_writers);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$Header$HeaderText$Name$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "POINTS TABLE", 
							"", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$Header$HeaderText$Name$"
							+ "English$txt_FirstName*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow1$Title$PointsData$"
							+ "select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
					
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "P", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow1$Title$PointsData$"
							+ "English$fig_Played*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "W", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow1$Title$PointsData$"
							+ "English$fig_Won*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "L", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow1$Title$PointsData$"
							+ "English$fig_Lost*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "PTS", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow1$Title$PointsData$"
							+ "English$fig_Points*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
					foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "NRR", "", null, 0, foreignLanguageDataList);
					CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow1$Title$PointsData$"
							+ "English$fig_NRR*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
		
					rowId = 1;
					for(int i=0; i<=leagueTable.getLeagueTeams().size()-1;i++) {
						rowId++;
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$AllDataGrp$DataGrp"
								+ "*FUNCTION*Grid*num_row SET " + rowId + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$AllDataGrp$DataGrp$MiniPartRow"
								+ rowId + "*ACTIVE SET 1\0", print_writers);
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$AllDataGrp$DataGrp$MiniPartRow" 
								+ rowId + "$Dehighlight$PointsData*TEXTURE*IMAGE SET " + text2Path + "EVENT" + " \0", print_writers);
						
						if(matchAllData.getSetup().getHomeTeam().getTeamName4().equalsIgnoreCase(leagueTable.getLeagueTeams().get(i).getTeamName())  
								|| matchAllData.getSetup().getAwayTeam().getTeamName4().equalsIgnoreCase(leagueTable.getLeagueTeams().get(i).getTeamName())) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow" + rowId + 
									"$Select_Row_Type*FUNCTION*Omo*vis_con SET 2\0", print_writers);
							containerName = "$Highlight";
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow" + rowId + 
									"$Select_Row_Type*FUNCTION*Omo*vis_con SET 1\0", print_writers);
							containerName = "$Dehighlight";
						}
						
						if(leagueTable.getLeagueTeams().get(i).getQualifiedStatus().trim() != null && 
								!leagueTable.getLeagueTeams().get(i).getQualifiedStatus().trim().isEmpty()) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow" + rowId + 
									containerName + "$txt_Rank*GEOM*TEXT SET " + leagueTable.getLeagueTeams().get(i).getQualifiedStatus().trim() + "\0", print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow" + rowId + 
									containerName + "$txt_Rank*GEOM*TEXT SET " + (rowId - 1) + "\0", print_writers);
						}
						
						for(Team team : Teams) {
							if(team.getTeamName4().equalsIgnoreCase(leagueTable.getLeagueTeams().get(i).getTeamName())) {
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow" + rowId + 
										containerName + "$Name$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_4, multilanguagedata, team.getTeamName1(), "", 
										null, 0, foreignLanguageDataList);
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow" + rowId + 
										containerName + "$Name$English$txt_Name*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
								break;
							}
						}
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow" + rowId + containerName 
								+ "$fig_Played*GEOM*TEXT SET " + leagueTable.getLeagueTeams().get(i).getPlayed() + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow" + rowId + containerName 
								+ "$fig_Won*GEOM*TEXT SET " + leagueTable.getLeagueTeams().get(i).getWon() + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow" + rowId + containerName 
								+ "$fig_Lost*GEOM*TEXT SET " + leagueTable.getLeagueTeams().get(i).getLost() + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow" + rowId + containerName 
								+ "$fig_Points*GEOM*TEXT SET " + leagueTable.getLeagueTeams().get(i).getPoints() + "\0", print_writers);
						switch (config.getBroadcaster()) {
						case Constants.APLT20:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow" + rowId + containerName 
									+ "$fig_NRR*GEOM*TEXT SET " + String.format("%.3f", leagueTable.getLeagueTeams().get(i).getNetRunRate()) + "\0", print_writers);
							break;
						default:
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$MiniPartRow" + rowId + containerName 
									+ "$fig_NRR*GEOM*TEXT SET " + String.format("%.2f", leagueTable.getLeagueTeams().get(i).getNetRunRate()) + "\0", print_writers);
							break;
						}
					}
					break;
				default:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$AllDataGrp$DataGrp"
							+ "*FUNCTION*Grid*num_row SET 4\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$Row1" + 
							"$Select_Row_Type*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$img_Flag*TEXTURE*IMAGE SET " + logoPath  + "EVENT \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$img_Base02*TEXTURE*IMAGE SET " + base2Path  + "EVENT \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$img_Base01*TEXTURE*IMAGE SET " + base1Path  + "EVENT \0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$Header$txt_FirstName"
							+ "*GEOM*TEXT SET POINTS TABLE\0", print_writers);
					
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$Row1$Players_Dehighlight$txt_Name"
							+ "*GEOM*TEXT SET \0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$Row1$Players_Dehighlight$fig_Points"
							+ "*GEOM*TEXT SET PTS\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$Row1$Players_Dehighlight$fig_Lost"
							+ "*GEOM*TEXT SET L\0", print_writers);
									
					rowId = 1;
					for(int i=0; i<=leagueTable.getLeagueTeams().size()-1;i++) {
						rowId++;
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$AllDataGrp$DataGrp"
								+ "*FUNCTION*Grid*num_row SET " + rowId + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$AllDataGrp$DataGrp$Row"
								+ rowId + "*ACTIVE SET 1\0", print_writers);
						
						if(matchAllData.getSetup().getHomeTeam().getTeamBadge().equalsIgnoreCase(leagueTable.getLeagueTeams().get(i).getTeamName())  
								|| matchAllData.getSetup().getAwayTeam().getTeamBadge().equalsIgnoreCase(leagueTable.getLeagueTeams().get(i).getTeamName())) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$Row" + rowId + 
									"$Select_Row_Type*FUNCTION*Omo*vis_con SET 1\0", print_writers);
							containerName = "$Players_Highlight";
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$Row" + rowId + 
									"$Select_Row_Type*FUNCTION*Omo*vis_con SET 0\0", print_writers);
							containerName = "$Players_Dehighlight";
						}
						
						if(leagueTable.getLeagueTeams().get(i).getQualifiedStatus().trim().equalsIgnoreCase("")) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$Row" + rowId + 
									containerName + "$txt_Rank*GEOM*TEXT SET " + (rowId - 1) + "\0", print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$Row" + rowId + 
									containerName + "$txt_Rank*GEOM*TEXT SET Q\0", print_writers);
						}
						
						for(Team team : Teams) {
							if(team.getTeamName4().equalsIgnoreCase(leagueTable.getLeagueTeams().get(i).getTeamName())) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$Row" + rowId 
										+ containerName + "$txt_Name*GEOM*TEXT SET " + team.getTeamName1() + "\0", print_writers);
							}
						}
						
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$Row" + rowId + containerName 
								+ "$fig_Played*GEOM*TEXT SET " + leagueTable.getLeagueTeams().get(i).getPlayed() + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$Row" + rowId + containerName 
								+ "$fig_Won*GEOM*TEXT SET " + leagueTable.getLeagueTeams().get(i).getWon() + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$Row" + rowId + containerName 
								+ "$fig_Lost*GEOM*TEXT SET " + leagueTable.getLeagueTeams().get(i).getLost() + "\0", print_writers);
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$Minis$Side" + WhichSide + "$PointsTale$DataGrp$Row" + rowId + containerName 
								+ "$fig_Points*GEOM*TEXT SET " + leagueTable.getLeagueTeams().get(i).getPoints() + "\0", print_writers);
					}
					break;
				}
				break;
			}
			break;
		}
		
			
		return Constants.OK;
	}
	
	public String PopulateLofHeader(int WhichSide, String whatToProcess,MatchAllData matchAllData) {
		switch (config.getBroadcaster().toUpperCase()) {
		case Constants.TG20: case Constants.APLT20:
			CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$TitleGrp$Title$select_Language*FUNCTION*Omo*vis_con SET ", 
					config, Constants.TG20, print_writers, foreignLanguageOmo);
			
			foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
			CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$TitleGrp$Title$English$txt_FirstName"
					+ "*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
			switch(whatToProcess) {
			case "Alt_Shift_K":
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$Cap$OrangeCap$select_Sponsor*FUNCTION*Omo*vis_con SET 1\0", print_writers);
				switch(config.getBroadcaster()) {
				case Constants.APLT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$Cap$OrangeCap$Sponsor$Base*ACTIVE SET 0\0", print_writers);
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$Cap$OrangeCap$Sponsor$img_Sopnsor*TEXTURE*IMAGE SET " 
							+ Constants.MT20_SPONSOR + "Vimal" + "\0", print_writers);
					break;
				}
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$Cap$select_Cap*FUNCTION*Omo*vis_con SET 1\0", print_writers);
				
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "ORANGE CAP", "", null, 0, foreignLanguageDataList);
				break;
			case "Alt_Shift_X":
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$Cap$Purplecap$select_Sponsor*FUNCTION*Omo*vis_con SET 1\0", print_writers);
				switch(config.getBroadcaster()) {
				case Constants.APLT20:
					CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$Cap$Purplecap$Sponsor$img_Sopnsor*TEXTURE*IMAGE SET " 
							+ Constants.MT20_SPONSOR + "IndusInd_Bank" + "\0", print_writers);
					break;
				}
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$Cap$select_Cap*FUNCTION*Omo*vis_con SET 2\0", print_writers);
				
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "PURPLE CAP", "", null, 0, foreignLanguageDataList);
				break;
			case "Alt_Shift_T":
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$Cap$select_Cap*FUNCTION*Omo*vis_con SET 0\0", print_writers);
				
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "MOST FOURS", "", null, 0, foreignLanguageDataList);
				break;
			case "Alt_Shift_V":
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$Cap$select_Cap*FUNCTION*Omo*vis_con SET 0\0", print_writers);
				
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "MOST SIXES", "", null, 0, foreignLanguageDataList);
				break;
			case "Alt_Shift_Z":
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$Cap$select_Cap*FUNCTION*Omo*vis_con SET "
						+ (config.getBroadcaster().equalsIgnoreCase(Constants.TG20)?"3":"0") + "\0", print_writers);
				
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "SUPER STRIKER OF THE SEASON", "", null, 0, foreignLanguageDataList);
				break;
			case "Alt_Shift_Y":
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$Cap$select_Cap*FUNCTION*Omo*vis_con SET 0\0", print_writers);
				
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "BEST ECONOMY", "", null, 0, foreignLanguageDataList);
				break;
			case "Alt_Shift_C":
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$Cap$select_Cap*FUNCTION*Omo*vis_con SET 0\0", print_writers);
				
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "HIGHEST INDIVIDUAL SCORES", "", null, 0, foreignLanguageDataList);
				break;
			case "Alt_Shift_B":
				CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$Cap$select_Cap*FUNCTION*Omo*vis_con SET 0\0", print_writers);
				
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "BEST FIGURES", "", null, 0, foreignLanguageDataList);
				break;
			}
			CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$TitleGrp$Title$English$txt_LastName*GEOM*TEXT SET ", 
					config, Constants.TG20, print_writers, foreignLanguageData);
			
			CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$TitleGrp$SubHead$select_Language*FUNCTION*Omo*vis_con SET ", 
					config, Constants.TG20, print_writers, foreignLanguageOmo);
			switch(whatToProcess) {
			case "Alt_Shift_Z":
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "MINIMUM 50 BALLS FACED", "", null, 0, foreignLanguageDataList);
				break;
			case "Alt_Shift_Y":
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.DICTIONARY, "", multilanguagedata, "MINIMUM 5 OVERS BOWLED", "", null, 0, foreignLanguageDataList);
				break;
			default:
				foreignLanguageData = CricketFunctions.AssembleMultiLanguageData("", "", multilanguagedata, "", "", null, 0, foreignLanguageDataList);
				break;
			}
			
			CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$TitleGrp$SubHead$English$txt_Hand*GEOM*TEXT SET ", 
					config, Constants.TG20, print_writers, foreignLanguageData);
			break;
		}
		
		return Constants.OK;
	}
	
	public String PopulateLofBody(int WhichSide, String whatToProcess,MatchAllData matchAllData) {
		switch (config.getBroadcaster().toUpperCase()) {
		case Constants.TG20: case Constants.APLT20:
			rowId = 0;
			CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ImageAll$select_Image*FUNCTION*Omo*vis_con SET 0\0", print_writers);
			switch(whatToProcess) {
			case "Alt_Shift_C":
				rowId = 0;
				for(int i = 0; i <= top_batsman_beststats.size() - 1 ; i++) {
					rowId = rowId + 1;
					if(rowId <= 6) {
						
						if(FirstPlayerId == top_batsman_beststats.get(i).getPlayer().getPlayerId()) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + "$select_Highlight"
									+ "*FUNCTION*Omo*vis_con SET 1\0", print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + "$select_Highlight"
									+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						}
						
						for(int j=0; j<2; j++) {
							
							if(j==0) {
								containerName ="$Dehighlight";
							}else {
								containerName ="$Highlight";
							}
							
							switch(config.getBroadcaster()) {
							case Constants.TG20: case Constants.APLT20:
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$PlayerName$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, top_batsman_beststats.get(i).getPlayer().getTicker_name(), 
										"", null, 0, foreignLanguageDataList);
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$PlayerName$English$txt_Name*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
								
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$TeamName$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_4, multilanguagedata, Teams.get(top_batsman_beststats.get(i).getPlayer().
										getTeamId() - 1).getTeamName1(), "", null, 0, foreignLanguageDataList);
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$TeamName$English$txt_TeamName*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
								break;
							}
							
							if(top_batsman_beststats.get(i).getBestEquation() % 2 == 0) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$txt_StatValue*GEOM*TEXT SET " + (top_batsman_beststats.get(i).getBestEquation() / 2) + "\0", print_writers);
							}else {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$txt_StatValue*GEOM*TEXT SET " + (top_batsman_beststats.get(i).getBestEquation() / 2) + "*" + "\0", print_writers);
							}
						}
					}
				}
				break;
			case "Alt_Shift_B":
				rowId = 0;
				for(int i = 0; i <= top_bowler_beststats.size() - 1 ; i++) {
					rowId = rowId + 1;
					if(rowId <= 6) {
						
						if(FirstPlayerId == top_bowler_beststats.get(i).getPlayer().getPlayerId()) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + "$select_Highlight"
									+ "*FUNCTION*Omo*vis_con SET 1\0", print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + "$select_Highlight"
									+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						}
						
						for(int j=0; j<2; j++) {
							
							if(j==0) {
								containerName ="$Dehighlight";
							}else {
								containerName ="$Highlight";
							}
							
							switch(config.getBroadcaster()) {
							case Constants.TG20: case Constants.APLT20:
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$PlayerName$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, top_bowler_beststats.get(i).getPlayer().getTicker_name(), 
										"", null, 0, foreignLanguageDataList);
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$PlayerName$English$txt_Name*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
								
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$TeamName$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_4, multilanguagedata, Teams.get(top_bowler_beststats.get(i).getPlayer().
										getTeamId() - 1).getTeamName1(), "", null, 0, foreignLanguageDataList);
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$TeamName$English$txt_TeamName*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
								break;
							}
							
							if(top_bowler_beststats.get(i).getBestEquation() % 1000 > 0) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$txt_StatValue*GEOM*TEXT SET " + ((top_bowler_beststats.get(i).getBestEquation() / 1000) +1) + "-" + (1000 - (top_bowler_beststats.get(i).getBestEquation() % 1000)) + "\0", print_writers);
							}
							else if(top_bowler_beststats.get(i).getBestEquation() % 1000 < 0) {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$txt_StatValue*GEOM*TEXT SET " + (top_bowler_beststats.get(i).getBestEquation() / 1000) + "-" + Math.abs(top_bowler_beststats.get(i).getBestEquation()) + "\0", print_writers);
							}else {
								CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$txt_StatValue*GEOM*TEXT SET " + (top_bowler_beststats.get(j).getBestEquation() / 1000) + "-" + "\0", print_writers);
							}
						}
					}
				}
				break;
			case "Alt_Shift_Z":
				rowId = 0;
				for(int i = 0; i <= tournament_stats.size() - 1 ; i++) {
					if(tournament_stats.get(i).getBallsFaced() >= 50) {
						rowId++;
						if(rowId>=6) break;
						
						if(FirstPlayerId == tournament_stats.get(i).getPlayer().getPlayerId()) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + "$select_Highlight"
									+ "*FUNCTION*Omo*vis_con SET 1\0", print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + "$select_Highlight"
									+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						}

						for(int j=0; j<2; j++) {
							
							if(j==0) {
								containerName ="$Dehighlight";
							}else {
								containerName ="$Highlight";
							}
							
							switch(config.getBroadcaster()) {
							case Constants.TG20: case Constants.APLT20:
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$PlayerName$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, tournament_stats.get(i).getPlayer().getTicker_name(), 
										"", null, 0, foreignLanguageDataList);
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$PlayerName$English$txt_Name*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
								
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$TeamName$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_4, multilanguagedata, Teams.get(tournament_stats.get(i).getPlayer().
										getTeamId() - 1).getTeamName1(), "", null, 0, foreignLanguageDataList);
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$TeamName$English$txt_TeamName*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
								break;
							}
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
									"$txt_StatValue*GEOM*TEXT SET " + CricketFunctions.generateStrikeRate(tournament_stats.get(i).getRuns(), tournament_stats.get(i).getBallsFaced(), 1) + "\0", print_writers);
						}
					}
				}
				break;
			case "Alt_Shift_Y":
				rowId = 0;
				for(int i = 0; i <= tournament_stats.size() - 1 ; i++) {
					if(tournament_stats.get(i).getBallsBowled() >= 30) {
						rowId++;
						if(rowId>=6) break;
						
						if(FirstPlayerId == tournament_stats.get(i).getPlayer().getPlayerId()) {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + "$select_Highlight"
									+ "*FUNCTION*Omo*vis_con SET 1\0", print_writers);
						}else {
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + "$select_Highlight"
									+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
						}

						for(int j=0; j<2; j++) {
							
							if(j==0) {
								containerName ="$Dehighlight";
							}else {
								containerName ="$Highlight";
							}
							
							switch(config.getBroadcaster()) {
							case Constants.TG20: case Constants.APLT20:
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$PlayerName$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, tournament_stats.get(i).getPlayer().getTicker_name(), 
										"", null, 0, foreignLanguageDataList);
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$PlayerName$English$txt_Name*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
								
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$TeamName$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
								foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_4, multilanguagedata, Teams.get(tournament_stats.get(i).getPlayer().
										getTeamId() - 1).getTeamName1(), "", null, 0, foreignLanguageDataList);
								CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
										"$TeamName$English$txt_TeamName*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
								break;
							}
							
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
									"$txt_StatValue*GEOM*TEXT SET " + CricketFunctions.getEconomy(tournament_stats.get(i).getRunsConceded(), tournament_stats.get(i).getBallsBowled(), 
											1, "-") + "\0", print_writers);
						}
					}
				}
				break;
			default:
				for(int i = 0; i <= tournament_stats.size() - 1 ; i++) {
					rowId++;
					if(rowId>=6) break;
					
					if(FirstPlayerId == tournament_stats.get(i).getPlayer().getPlayerId()) {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + "$select_Highlight"
								+ "*FUNCTION*Omo*vis_con SET 1\0", print_writers);
					}else {
						CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + "$select_Highlight"
								+ "*FUNCTION*Omo*vis_con SET 0\0", print_writers);
					}
					
					for(int j=0; j<2; j++) {
						if(j==0) {
							containerName ="$Dehighlight";
						}else {
							containerName ="$Highlight";
						}
						
						switch(config.getBroadcaster()) {
						case Constants.TG20: case Constants.APLT20:
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
									"$PlayerName$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.PLAYER, CricketUtil.TICKERNAME, multilanguagedata, tournament_stats.get(i).getPlayer().getTicker_name(), 
									"", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
									"$PlayerName$English$txt_Name*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
							
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
									"$TeamName$select_Language*FUNCTION*Omo*vis_con SET ", config, Constants.TG20, print_writers, foreignLanguageOmo);
							foreignLanguageData = CricketFunctions.AssembleMultiLanguageData(CricketUtil.TEAM, CricketUtil.TEAMNAME_4, multilanguagedata, Teams.get(tournament_stats.get(i).getPlayer().
									getTeamId() - 1).getTeamName1(), "", null, 0, foreignLanguageDataList);
							CricketFunctions.DoadWriteVariousLanguageTextToEachViz("RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
									"$TeamName$English$txt_TeamName*GEOM*TEXT SET ", config, Constants.TG20, print_writers, foreignLanguageData);
							break;
						}
						
						switch (whatToProcess) {
						case "Alt_Shift_K":
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
									"$txt_StatValue*GEOM*TEXT SET " + tournament_stats.get(i).getRuns() + "\0", print_writers);
							break;
						case "Alt_Shift_X":
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
									"$txt_StatValue*GEOM*TEXT SET " + tournament_stats.get(i).getWickets() + "\0", print_writers);
							break;
						case "Alt_Shift_T":
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
									"$txt_StatValue*GEOM*TEXT SET " + tournament_stats.get(i).getFours() + "\0", print_writers);
							break;
						case "Alt_Shift_V":
							CricketFunctions.DoadWriteCommandToAllViz("-1 RENDERER*FRONT_LAYER*TREE*$LOF_LeaderBoard$Main$ShiftForImage$DataAll$Data$Row" + rowId + containerName + 
									"$txt_StatValue*GEOM*TEXT SET " + tournament_stats.get(i).getSixes() + "\0", print_writers);
							break;
						}
					}
				}
				break;
			}
			break;
		}
		
		return Constants.OK;
	}
	
}
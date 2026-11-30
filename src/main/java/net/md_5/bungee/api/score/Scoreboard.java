package net.md_5.bungee.api.score;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import lombok.Generated;

public class Scoreboard {
   private String name;
   private Position position;
   private final Map<String, Objective> objectives = new HashMap();
   private final Map<String, Score> scores = new HashMap();
   private final Map<String, Team> teams = new HashMap();

   public Collection<Objective> getObjectives() {
      return Collections.unmodifiableCollection(this.objectives.values());
   }

   public Collection<Score> getScores() {
      return Collections.unmodifiableCollection(this.scores.values());
   }

   public Collection<Team> getTeams() {
      return Collections.unmodifiableCollection(this.teams.values());
   }

   public void addObjective(Objective objective) {
      Preconditions.checkNotNull(objective, "objective");
      if (!this.objectives.containsKey(objective.getName())) {
         this.objectives.put(objective.getName(), objective);
      }

   }

   public void addScore(Score score) {
      Preconditions.checkNotNull(score, "score");
      this.scores.put(score.getItemName(), score);
   }

   public Score getScore(String name) {
      return (Score)this.scores.get(name);
   }

   public void addTeam(Team team) {
      Preconditions.checkNotNull(team, "team");
      if (!this.teams.containsKey(team.getName())) {
         this.teams.put(team.getName(), team);
      }

   }

   public Team getTeam(String name) {
      return (Team)this.teams.get(name);
   }

   public Objective getObjective(String name) {
      return (Objective)this.objectives.get(name);
   }

   public void removeObjective(String objectiveName) {
      this.objectives.remove(objectiveName);
   }

   public void removeScore(String scoreName) {
      this.scores.remove(scoreName);
   }

   public void removeTeam(String teamName) {
      this.teams.remove(teamName);
   }

   public void clear() {
      this.name = null;
      this.position = null;
      this.objectives.clear();
      this.scores.clear();
      this.teams.clear();
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public Position getPosition() {
      return this.position;
   }

   @Generated
   public void setName(String name) {
      this.name = name;
   }

   @Generated
   public void setPosition(Position position) {
      this.position = position;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Scoreboard)) {
         return false;
      } else {
         Scoreboard other = (Scoreboard)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$name = this.getName();
            Object other$name = other.getName();
            if (this$name == null) {
               if (other$name != null) {
                  return false;
               }
            } else if (!this$name.equals(other$name)) {
               return false;
            }

            Object this$position = this.getPosition();
            Object other$position = other.getPosition();
            if (this$position == null) {
               if (other$position != null) {
                  return false;
               }
            } else if (!this$position.equals(other$position)) {
               return false;
            }

            Object this$objectives = this.getObjectives();
            Object other$objectives = other.getObjectives();
            if (this$objectives == null) {
               if (other$objectives != null) {
                  return false;
               }
            } else if (!this$objectives.equals(other$objectives)) {
               return false;
            }

            Object this$scores = this.getScores();
            Object other$scores = other.getScores();
            if (this$scores == null) {
               if (other$scores != null) {
                  return false;
               }
            } else if (!this$scores.equals(other$scores)) {
               return false;
            }

            Object this$teams = this.getTeams();
            Object other$teams = other.getTeams();
            if (this$teams == null) {
               if (other$teams != null) {
                  return false;
               }
            } else if (!this$teams.equals(other$teams)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Scoreboard;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      Object $position = this.getPosition();
      result = result * 59 + ($position == null ? 43 : $position.hashCode());
      Object $objectives = this.getObjectives();
      result = result * 59 + ($objectives == null ? 43 : $objectives.hashCode());
      Object $scores = this.getScores();
      result = result * 59 + ($scores == null ? 43 : $scores.hashCode());
      Object $teams = this.getTeams();
      result = result * 59 + ($teams == null ? 43 : $teams.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.getName();
      return "Scoreboard(name=" + var10000 + ", position=" + String.valueOf(this.getPosition()) + ", objectives=" + String.valueOf(this.getObjectives()) + ", scores=" + String.valueOf(this.getScores()) + ", teams=" + String.valueOf(this.getTeams()) + ")";
   }
}

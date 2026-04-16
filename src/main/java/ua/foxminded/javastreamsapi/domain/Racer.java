package ua.foxminded.javastreamsapi.domain;

import java.util.Objects;

public class Racer {

    private final String abbreviation;
    private final String racerName;
    private final String teamName;

    private Racer(Builder builder) {
        this.abbreviation = builder.abbreviation;
        this.racerName = builder.racerName;
        this.teamName = builder.teamName;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public String getRacerName() {
        return racerName;
    }

    public String getTeamName() {
        return teamName;
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Racer racer)) {
            return false;
        }
        return Objects.equals(abbreviation, racer.abbreviation) &&
                Objects.equals(racerName, racer.racerName) &&
                Objects.equals(teamName, racer.teamName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(abbreviation, racerName, teamName);
    }

    @Override
    public String toString() {
        return "Racer{" +
                "abbreviation='" + abbreviation + '\'' +
                ", racerName='" + racerName + '\'' +
                ", teamName='" + teamName + '\'' +
                '}';
    }

    public static class Builder {
        private String abbreviation;
        private String racerName;
        private String teamName;


        private Builder() {
        }

        public Racer build() {
            return new Racer(this);
        }

        public Builder abbreviation(String abbreviation) {
            this.abbreviation = abbreviation;
            return this;
        }

        public Builder racerName(String racerName) {
            this.racerName = racerName;
            return this;
        }

        public Builder teamName(String teamName) {
            this.teamName = teamName;
            return this;
        }
    }
}

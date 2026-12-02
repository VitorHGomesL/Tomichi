package io.github.vitorhgomesl.tomichi.model;

public class SupportRelationship {
    private Long relationshipId;
    private final UserPerformer userPerformer;
    private final UserSupporter userSupporter;

    public SupportRelationship(
            UserPerformer userPerformer,
            UserSupporter userSupporter) {
        this.userPerformer = userPerformer;
        this.userSupporter = userSupporter;
        //this.relationshipId = relationshipId;
    }

    public Long getRelationshipId() {
        return relationshipId;
    }

    public UserPerformer getUserPerformer() {
        return userPerformer;
    }

    public UserSupporter getUserSupporter() {
        return userSupporter;
    }
}

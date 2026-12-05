package io.github.vitorhgomesl.tomichi.domain.model;

public class SupportRelationshipModel {
    private Long relationshipId;
    private final UserPerformerModel userPerformer;
    private final UserSupporterModel userSupporter;

    public SupportRelationshipModel(
            UserPerformerModel userPerformer,
            UserSupporterModel userSupporter) {
        this.userPerformer = userPerformer;
        this.userSupporter = userSupporter;
        //this.relationshipId = relationshipId;
    }

    public Long getRelationshipId() {
        return relationshipId;
    }

    public UserPerformerModel getUserPerformer() {
        return userPerformer;
    }

    public UserSupporterModel getUserSupporter() {
        return userSupporter;
    }
}

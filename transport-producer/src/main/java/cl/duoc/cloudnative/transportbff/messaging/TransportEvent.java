package cl.duoc.cloudnative.transportbff.messaging;

public class TransportEvent {

    private String action;    // CREATED / UPDATED / DELETED
    private String entity;    // Vehicle / Schedule / etc
    private String entityId;  // id como String
    private Object payload;   // objeto serializable a JSON
    private String timestamp; // ✅ antes Instant

    public TransportEvent() {}

    public TransportEvent(
            String action,
            String entity,
            String entityId,
            Object payload,
            String timestamp
    ) {
        this.action = action;
        this.entity = entity;
        this.entityId = entityId;
        this.payload = payload;
        this.timestamp = timestamp;
    }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getEntity() { return entity; }
    public void setEntity(String entity) { this.entity = entity; }

    public String getEntityId() { return entityId; }
    public void setEntityId(String entityId) { this.entityId = entityId; }

    public Object getPayload() { return payload; }
    public void setPayload(Object payload) { this.payload = payload; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}

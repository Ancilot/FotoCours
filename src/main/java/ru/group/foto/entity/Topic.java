package ru.group.foto.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "topic", schema = "studio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Topic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_topic")
    private Integer idTopic;

    @Column(name = "topic", nullable = false)
    private String topic;

    public Integer getIdTopic() { return idTopic; }
    public void setIdTopic(Integer idTopic) { this.idTopic = idTopic; }
    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }
}


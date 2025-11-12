package model;

import jakarta.persistence.*;

import java.lang.reflect.Type;

@Entity
@Table(name = "card")
public class Card {
    // idcard, code, type(enum)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cardid")
    private Integer cardid;

    @Column(name = "code", length = 127, nullable = false)
    private String code;

    @Column(name = "type", nullable = false)
    @Enumerated(EnumType.STRING)
    private TypeEducation type;

    @OneToOne(mappedBy = "identification")
    private Student owner;

    public Integer getCardid() {
        return cardid;
    }

    public void setCardid(Integer cardid) {
        this.cardid = cardid;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public TypeEducation getType() {
        return type;
    }

    public void setType(TypeEducation type) {
        this.type = type;
    }

    public Student getOwner() {
        return owner;
    }

    public void setOwner(Student owner) {
        this.owner = owner;
    }
}

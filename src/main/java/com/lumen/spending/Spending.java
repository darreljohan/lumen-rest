package com.lumen.spending;

import com.lumen.dailyNote.DailyNote;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Spending")
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class Spending {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

    private Double amount;
    private String description;
    private SpendingCategory spendingCategory;

	@ManyToOne
	@JoinColumn(name = "daily_note_id")
	private DailyNote dailyNote;
}

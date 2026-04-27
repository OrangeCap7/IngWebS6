package tpspring.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Todo {
    @Id
    @GeneratedValue
	protected long id;
	protected String title;
	protected String description;
	protected List<Category> categories;

	@ManyToOne
    @JsonIgnore
    protected TodoList todoList;

	protected String owner;

/**
	 * Temporary constructor for TP1
 */
	public Todo(long id, String title) {

		this.id = id;
		this.title = title;
		description = "";
		categories = new ArrayList<>();
	}

	@Override
	public String toString() {
		return "Todo [id=" + id + ", title=" + title
				+ ", description=" + description + ", categories=" + categories + "]";
	}
}

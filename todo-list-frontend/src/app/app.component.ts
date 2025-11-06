import {Component} from '@angular/core';
import {Todo, TodoService} from "./todo.service";
import {Observable} from "rxjs";

@Component({
  selector: 'app-root',
  template: `
    <div class="title">
      <h1>
        A list of TODOs
      </h1>
    </div>
    <div class="list">
      <label for="search">Search...</label>
      <input [(ngModel)]="filtered_text" id="search" type="text" (input)="on_input_search()">
      <app-progress-bar *ngIf="!has_finished_loading"></app-progress-bar>
      <app-todo-item *ngFor="let todo of filtered_todos" [item]="todo" (click)="on_click_remove_todo(todo.id)"></app-todo-item>
    </div>
  `,
  styleUrls: ['app.component.scss']
})
export class AppComponent {

  readonly todos$: Observable<Todo[]>;
  has_finished_loading: boolean = false
  cached_todos: Todo[] = []
  filtered_todos: Todo[] = []
  filtered_text: string = ""

  constructor(private todoService: TodoService) {
    this.todos$ = todoService.getAll();
	this.cache_data()
}

  cache_data():void
  {
	// for cashing I could just
	// this.todo$.pipe(shareReplay())
	// and use the observable instead of cached_todos
	// and if I did that I would need to recreate the observable 
	// each time I removed something
	// this is only to make the search fluid btw
	this.todos$.subscribe({
		error: _ => {
			alert('Could not reach the server!\nPlease try again later')
			// I don't know how to feel about this, on the one hand
			// it's not loading anymore since it failed
			// on the other hand...
			// it failed, so it can be seem as still loading by the user
			this.has_finished_loading = true
		},
		next: value => this.cached_todos = value,
		complete: () => {
			this.filtered_todos = this.cached_todos.filter(x => x.task.toLowerCase().includes(this.filtered_text.toLowerCase()))
			this.has_finished_loading = true
		}
	})
  }

  on_input_search():void
  {
	this.filtered_todos = this.cached_todos.filter(x => x.task.toLowerCase().includes(this.filtered_text.toLowerCase()))
  }

  on_click_remove_todo(id:number):void
  {
	if (!this.has_finished_loading)
	{
		return
	}
	this.has_finished_loading = false
	this.todoService.remove(id).subscribe({
		error: _ => {
			this.has_finished_loading = true
			// this should be done with a proper and nicely styled message
			alert("Couldn't remove todo!\nPlease try again later!")
		},
		complete: () => {
			this.cache_data()
		}
	})
  }
}

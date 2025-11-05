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
      <app-todo-item *ngFor="let todo of filtered_todos" [item]="todo"></app-todo-item>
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

  constructor(todoService: TodoService) {
    this.todos$ = todoService.getAll();
	// for cashing I could just
	// this.todo$.pipe(shareReplay())
	// and use the observable instead of cached_todos
	// but I decided to not touch that a lot
	this.todos$.subscribe({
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
}

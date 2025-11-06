import {inject, Injectable} from '@angular/core';
import {Observable} from "rxjs";
import {HttpClient} from '@angular/common/http'
import { environment } from 'src/environments/environment';

export interface Todo {
  id: number;
  task: string;
  priority: 1 | 2 | 3;
}

@Injectable({
  providedIn: 'root'
})
export class TodoService {

	private http_client = inject(HttpClient);


  getAll(): Observable<Todo[]> {
    return this.http_client.get<Todo[]>(environment.backend_endpoint + '/todo')
  }

  remove(id: number): Observable<void> {
    return this.http_client.delete<void>(environment.backend_endpoint + `/todo/${id}`)
  }
}

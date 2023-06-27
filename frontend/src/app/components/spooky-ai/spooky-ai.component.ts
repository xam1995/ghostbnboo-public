import {Component, Input} from '@angular/core';

@Component({
  selector: 'app-spooky-ai',
  templateUrl: './spooky-ai.component.html',
  styleUrls: ['./spooky-ai.component.css']
})
export class SpookyAiComponent {
  @Input()
  method: Function = {} as Function;

  callMethod() {
    this.method();
  }
}

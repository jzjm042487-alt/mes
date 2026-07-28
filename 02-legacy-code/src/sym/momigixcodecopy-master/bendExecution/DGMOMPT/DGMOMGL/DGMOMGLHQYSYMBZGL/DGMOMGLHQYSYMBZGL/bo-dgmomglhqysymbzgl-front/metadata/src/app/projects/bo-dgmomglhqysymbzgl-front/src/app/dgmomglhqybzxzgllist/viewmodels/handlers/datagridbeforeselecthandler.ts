
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';


@Injectable()
@NgCommandHandler({
    commandName: 'dataGridBeforeSelect'
})
export class dataGridBeforeSelectHandler extends CommandHandler {
    constructor(
    ) {
        super();
    }

    schedule() {
    }
}

import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';


@Injectable()
@NgCommandHandler({
    commandName: 'method1'
})
export class method1Handler extends CommandHandler {
    constructor(
    ) {
        super();
    }

    schedule() {
    }
}
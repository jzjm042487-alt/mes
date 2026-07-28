
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';


@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick'
})
export class toolBarItemClickHandler extends CommandHandler {
    constructor(
    ) {
        super();
    }

    schedule() {
    }
}
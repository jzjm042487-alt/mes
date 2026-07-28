
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';


@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick3'
})
export class toolBarItemClick3Handler extends CommandHandler {
    constructor(
    ) {
        super();
    }

    schedule() {
    }
}
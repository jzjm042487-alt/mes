
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';


@Injectable()
@NgCommandHandler({
    commandName: 'momNumberFieldValueChanged'
})
export class momNumberFieldValueChangedHandler extends CommandHandler {
    constructor(
    ) {
        super();
    }

    schedule() {
    }
}
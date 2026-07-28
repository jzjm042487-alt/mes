
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';


@Injectable()
@NgCommandHandler({
    commandName: 'momInventoryNumberFieldValueChanged'
})
export class momInventoryNumberFieldValueChangedHandler extends CommandHandler {
    constructor(
    ) {
        super();
    }

    schedule() {
    }
}
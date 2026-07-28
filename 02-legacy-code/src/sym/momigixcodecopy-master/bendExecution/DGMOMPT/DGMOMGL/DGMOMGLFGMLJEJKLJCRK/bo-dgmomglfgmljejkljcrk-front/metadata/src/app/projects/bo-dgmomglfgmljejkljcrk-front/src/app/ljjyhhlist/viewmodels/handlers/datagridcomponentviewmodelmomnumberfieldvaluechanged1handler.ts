
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';


@Injectable()
@NgCommandHandler({
    commandName: 'datagridcomponentviewmodelmomNumberFieldValueChanged1'
})
export class datagridcomponentviewmodelmomNumberFieldValueChanged1Handler extends CommandHandler {
    constructor(
    ) {
        super();
    }

    schedule() {
    }
}
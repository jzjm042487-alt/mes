
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';


@Injectable()
@NgCommandHandler({
    commandName: 'momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging'
})
export class momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChangingHandler extends CommandHandler {
    constructor(
    ) {
        super();
    }

    schedule() {
    }
}
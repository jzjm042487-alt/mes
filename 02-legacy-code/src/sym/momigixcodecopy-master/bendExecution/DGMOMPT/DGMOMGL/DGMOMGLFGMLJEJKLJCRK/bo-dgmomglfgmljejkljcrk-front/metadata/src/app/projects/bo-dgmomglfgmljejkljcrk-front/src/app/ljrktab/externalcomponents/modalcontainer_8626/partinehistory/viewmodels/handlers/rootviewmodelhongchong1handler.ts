
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { PartInehistoryFrmControllerService as PartInehistoryFrmControllerService1 } from '../../services/partinehistory_frm_controller';
import { CardDataService as CardDataService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelhongchong1'
})
export class Modalcontainer8626partinehistoryrootviewmodelhongchong1Handler extends CommandHandler {
    constructor(
        public _PartInehistoryFrmControllerService1: PartInehistoryFrmControllerService1,
        public _CardDataService1: CardDataService1
    ) {
        super();
    }

    schedule() {
        this.addTask('hongchong', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainid}'
                    ];
            return this.invoke(this._PartInehistoryFrmControllerService1, 'hongchong', args, context);
        });

        this.addTask('update', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._CardDataService1, 'update', args, context);
        });

        this.addLink('hongchong', 'update', `1==1`);
    }
}
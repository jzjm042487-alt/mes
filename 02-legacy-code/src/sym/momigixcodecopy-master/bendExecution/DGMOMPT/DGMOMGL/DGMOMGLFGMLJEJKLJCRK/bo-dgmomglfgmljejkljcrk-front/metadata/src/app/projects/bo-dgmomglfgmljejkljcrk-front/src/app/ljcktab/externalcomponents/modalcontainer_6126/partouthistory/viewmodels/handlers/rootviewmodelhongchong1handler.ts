
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { PartOuthistoryFrmControllerService as PartOuthistoryFrmControllerService1 } from '../../services/partouthistory_frm_controller';
import { CardDataService as CardDataService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelhongchong1'
})
export class Modalcontainer6126partouthistoryrootviewmodelhongchong1Handler extends CommandHandler {
    constructor(
        public _PartOuthistoryFrmControllerService1: PartOuthistoryFrmControllerService1,
        public _CardDataService1: CardDataService1
    ) {
        super();
    }

    schedule() {
        this.addTask('hongchong', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainid}'
                    ];
            return this.invoke(this._PartOuthistoryFrmControllerService1, 'hongchong', args, context);
        });

        this.addTask('update', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._CardDataService1, 'update', args, context);
        });

        this.addLink('hongchong', 'update', `1==1`);
    }
}
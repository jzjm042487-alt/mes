
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer1443dgmomglsymbzglwhformAboutUsersEntity } from './aboutusersentity';
import { Modalcontainer1443dgmomglsymbzglwhformBillStateC493Entity } from './billstatec493entity';
import { Modalcontainer1443dgmomglsymbzglwhformProcessInstance7a2eEntity } from './processinstance7a2eentity';
import { Modalcontainer1443dgmomglsymbzglwhformAdministrativeInfo9431Entity } from './administrativeinfo9431entity';
import { Modalcontainer1443dgmomglsymbzglwhformGCJMSYMGCGLBd7cEntity } from './gcjmsymgcglbd7centity';
import { Modalcontainer1443dgmomglsymbzglwhformGCJMHQYGZZXGL7aceEntity } from './gcjmhqygzzxgl7aceentity';
import { Modalcontainer1443dgmomglsymbzglwhformDgYjylineManagement7a57Entity } from './dgyjylinemanagement7a57entity';

@NgEntity({
    originalCode: "DGMOMGLHQYBZGL",
    nodeCode: "dgmomglhqybzgls"
})
export class Modalcontainer1443dgmomglsymbzglwhformDGMOMGLHQYBZGLEntity extends Entity {

    @NgField({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'Version',
        dataField: 'version',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Version',
        enableTimeZone: true,
    })
    version: string;

    @NgField({
        originalDataField: 'MomTeamCode',
        dataField: 'momTeamCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTeamCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTeamCode: string;

    @NgField({
        originalDataField: 'MomTeamName',
        dataField: 'momTeamName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTeamName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTeamName: string;

    @NgField({
        originalDataField: 'MomAffFactory',
        dataField: 'momAffFactory',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAffFactory',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAffFactory: string;

    @NgField({
        originalDataField: 'MomAffWorkCenter',
        dataField: 'momAffWorkCenter',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAffWorkCenter',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAffWorkCenter: string;

    @NgField({
        originalDataField: 'MomBy1',
        dataField: 'momBy1',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy1',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy1: string;

    @NgField({
        originalDataField: 'MomBy2',
        dataField: 'momBy2',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy2',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy2: string;

    @NgField({
        originalDataField: 'MomBy3',
        dataField: 'momBy3',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy3',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy3: string;

    @NgField({
        originalDataField: 'MomBy4',
        dataField: 'momBy4',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy4',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy4: string;

    @NgField({
        originalDataField: 'MomBy5',
        dataField: 'momBy5',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy5',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy5: string;

    @NgField({
        originalDataField: 'MomBy6',
        dataField: 'momBy6',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy6',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy6: string;

    @NgField({
        originalDataField: 'MomBy7',
        dataField: 'momBy7',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy7',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy7: string;

    @NgField({
        originalDataField: 'MomBy8',
        dataField: 'momBy8',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy8',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy8: string;

    @NgField({
        originalDataField: 'MomBy9',
        dataField: 'momBy9',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy9',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy9: string;

    @NgField({
        originalDataField: 'MomBy10',
        dataField: 'momBy10',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy10',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy10: string;

    @NgField({
        originalDataField: 'MomlsAbandon',
        dataField: 'momlsAbandon',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: 'True',
        path: 'MomlsAbandon',
    })
    momlsAbandon: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'Momremarks',
        dataField: 'momremarks',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momremarks',

        validRules: [
            {
                type: 'maxLength',
                constraints: [5200],
                message: '最大长度为5200',
            }
        ]
    })
    momremarks: string;

    @NgField({
        originalDataField: 'MomBy11',
        dataField: 'momBy11',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy11',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy11: string;

    @NgField({
        originalDataField: 'MomBy12',
        dataField: 'momBy12',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy12',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy12: string;

    @NgField({
        originalDataField: 'MomBy13',
        dataField: 'momBy13',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy13',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy13: string;

    @NgField({
        originalDataField: 'MomBy14',
        dataField: 'momBy14',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy14',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy14: string;

    @NgField({
        originalDataField: 'MomBy15',
        dataField: 'momBy15',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy15',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy15: string;

    @NgField({
        originalDataField: 'WorkshopCode',
        dataField: 'workshopCode',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'WorkshopCode',
    })
    workshopCode: any;

    @NgList({
        dataField: 'aboutUserss',
        originalDataField: '',
        type: Modalcontainer1443dgmomglsymbzglwhformAboutUsersEntity

    })

    aboutUserss: EntityList<Modalcontainer1443dgmomglsymbzglwhformAboutUsersEntity>;
    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: Modalcontainer1443dgmomglsymbzglwhformBillStateC493Entity
    })
    billStatus: Modalcontainer1443dgmomglsymbzglwhformBillStateC493Entity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: Modalcontainer1443dgmomglsymbzglwhformProcessInstance7a2eEntity
    })
    processInstance: Modalcontainer1443dgmomglsymbzglwhformProcessInstance7a2eEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer1443dgmomglsymbzglwhformAdministrativeInfo9431Entity
    })
    momCreateEdit: Modalcontainer1443dgmomglsymbzglwhformAdministrativeInfo9431Entity;
    @NgObject({
        dataField: 'momAssociatedFactory',
        originalDataField: 'MomAssociatedFactory',
        type: Modalcontainer1443dgmomglsymbzglwhformGCJMSYMGCGLBd7cEntity
    })
    momAssociatedFactory: Modalcontainer1443dgmomglsymbzglwhformGCJMSYMGCGLBd7cEntity;
    @NgObject({
        dataField: 'momAssociatedWorkCenter',
        originalDataField: 'MomAssociatedWorkCenter',
        type: Modalcontainer1443dgmomglsymbzglwhformGCJMHQYGZZXGL7aceEntity
    })
    momAssociatedWorkCenter: Modalcontainer1443dgmomglsymbzglwhformGCJMHQYGZZXGL7aceEntity;
    @NgObject({
        dataField: 'momProductionLine',
        originalDataField: 'MomProductionLine',
        type: Modalcontainer1443dgmomglsymbzglwhformDgYjylineManagement7a57Entity
    })
    momProductionLine: Modalcontainer1443dgmomglsymbzglwhformDgYjylineManagement7a57Entity;
}
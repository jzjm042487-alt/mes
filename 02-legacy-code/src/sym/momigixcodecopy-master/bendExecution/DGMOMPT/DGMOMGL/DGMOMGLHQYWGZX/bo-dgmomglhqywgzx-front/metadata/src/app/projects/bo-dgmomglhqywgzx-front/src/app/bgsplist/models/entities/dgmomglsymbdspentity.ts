
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { BillState493eEntity } from './billstate493eentity';
import { ProcessInstance54d6Entity } from './processinstance54d6entity';
import { AttachmentInfo401bEntity } from './attachmentinfo401bentity';

@NgEntity({
    originalCode: "DGMOMGLSYMBDSP",
    nodeCode: "dgmomglsymbdsps",
    allowEmpty: true
})
export class DGMOMGLSYMBDSPEntity extends Entity {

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
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomJobNumber',
        dataField: 'momJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [50],
                message: '最大长度为50',
            }
        ]
    })
    momJobNumber: string;

    @NgField({
        originalDataField: 'MomPartNumber',
        dataField: 'momPartNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [50],
                message: '最大长度为50',
            }
        ]
    })
    momPartNumber: string;

    @NgField({
        originalDataField: 'MomComponentNum',
        dataField: 'momComponentNum',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomComponentNum',

        validRules: [
            {
                type: 'maxLength',
                constraints: [50],
                message: '最大长度为50',
            }
        ]
    })
    momComponentNum: string;

    @NgField({
        originalDataField: 'MomProcessNumber',
        dataField: 'momProcessNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProcessNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProcessNumber: string;

    @NgField({
        originalDataField: 'MomChecker',
        dataField: 'momChecker',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomChecker',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momChecker: string;

    @NgField({
        originalDataField: 'MomCheckTime',
        dataField: 'momCheckTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomCheckTime',
        enableTimeZone: true,
    })
    momCheckTime: string;

    @NgField({
        originalDataField: 'MomFormName',
        dataField: 'momFormName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFormName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFormName: string;

    @NgField({
        originalDataField: 'MomConfirmBy',
        dataField: 'momConfirmBy',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomConfirmBy',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momConfirmBy: string;

    @NgField({
        originalDataField: 'MomConfirmTime',
        dataField: 'momConfirmTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomConfirmTime',
        enableTimeZone: true,
    })
    momConfirmTime: string;

    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: BillState493eEntity
    })
    billStatus: BillState493eEntity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: ProcessInstance54d6Entity
    })
    processInstance: ProcessInstance54d6Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AttachmentInfo401bEntity
    })
    momCreateEdit: AttachmentInfo401bEntity;
}
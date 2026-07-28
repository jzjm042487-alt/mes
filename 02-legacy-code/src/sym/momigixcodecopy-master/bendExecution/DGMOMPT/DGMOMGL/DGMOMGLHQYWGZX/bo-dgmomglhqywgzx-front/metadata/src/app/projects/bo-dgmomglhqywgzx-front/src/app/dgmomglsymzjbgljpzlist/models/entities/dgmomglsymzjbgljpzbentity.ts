
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfoE083Entity } from './administrativeinfoe083entity';

@NgEntity({
    originalCode: "DGMOMGLSYMZJBGLJPZB",
    nodeCode: "dgmomglsymzjbgljpzbs",
    allowEmpty: true
})
export class DGMOMGLSYMZJBGLJPZBEntity extends Entity {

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
        originalDataField: 'MomQcFormId',
        dataField: 'momQcFormId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomQcFormId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momQcFormId: string;

    @NgField({
        originalDataField: 'MomQcFormName',
        dataField: 'momQcFormName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomQcFormName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momQcFormName: string;

    @NgField({
        originalDataField: 'MomVisitUrl',
        dataField: 'momVisitUrl',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomVisitUrl',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momVisitUrl: string;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoE083Entity
    })
    momCreateEdit: AdministrativeInfoE083Entity;
}
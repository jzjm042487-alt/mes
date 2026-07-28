
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfoA837Entity } from './administrativeinfoa837entity';
import { GCJMSYMGCGLC3C4Entity } from './gcjmsymgcglc3c4entity';

@NgEntity({
    originalCode: "DGMOMGLSYMCSGL",
    nodeCode: "dgmomglsymcsgls",
    allowEmpty: true
})
export class DGMOMGLSYMCSGLEntity extends Entity {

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
        originalDataField: 'MomManufacturer',
        dataField: 'momManufacturer',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomManufacturer',

        validRules: [
            {
                type: 'maxLength',
                constraints: [200],
                message: '最大长度为200',
            }
        ]
    })
    momManufacturer: string;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoA837Entity
    })
    momCreateEdit: AdministrativeInfoA837Entity;
    @NgObject({
        dataField: 'momWorkShopID',
        originalDataField: 'MomWorkShopID',
        type: GCJMSYMGCGLC3C4Entity
    })
    momWorkShopID: GCJMSYMGCGLC3C4Entity;
}
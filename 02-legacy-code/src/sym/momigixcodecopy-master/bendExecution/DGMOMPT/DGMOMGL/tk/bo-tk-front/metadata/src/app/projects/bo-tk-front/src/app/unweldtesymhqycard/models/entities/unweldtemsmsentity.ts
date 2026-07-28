
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfoA3deEntity } from './administrativeinfoa3deentity';
import { DgMomFgmWeldTypeCeC3Entity } from './dgmomfgmweldtypecec3entity';
import { DGMOMGLHQYCZGLB58dEntity } from './dgmomglhqyczglb58dentity';
import { DGMOMGLHQYCZGL9e28Entity } from './dgmomglhqyczgl9e28entity';
import { DgMomFgmTSnode807aEntity } from './dgmomfgmtsnode807aentity';
import { DgMomFgmTSmethod7414Entity } from './dgmomfgmtsmethod7414entity';

@NgEntity({
    originalCode: "UnWeldTemsms",
    nodeCode: "unWeldTemsmss",
    allowEmpty: true
})
export class UnWeldTemsmsEntity extends Entity {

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
        originalDataField: 'ParentID',
        dataField: 'parentID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ParentID',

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
    parentID: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomWeldNum',
        dataField: 'momWeldNum',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomWeldNum',
    })
    momWeldNum: any;

    @NgField({
        originalDataField: 'MomWoodMaterialWJ',
        dataField: 'momWoodMaterialWJ',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWoodMaterialWJ',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momWoodMaterialWJ: string;

    @NgField({
        originalDataField: 'MomWoodMaterialBH',
        dataField: 'momWoodMaterialBH',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWoodMaterialBH',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momWoodMaterialBH: string;

    @NgField({
        originalDataField: 'MomSonMaterialWJ',
        dataField: 'momSonMaterialWJ',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSonMaterialWJ',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momSonMaterialWJ: string;

    @NgField({
        originalDataField: 'MomSonMaterialBH',
        dataField: 'momSonMaterialBH',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSonMaterialBH',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momSonMaterialBH: string;

    @NgField({
        originalDataField: 'MomBreakagePattern',
        dataField: 'momBreakagePattern',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBreakagePattern',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momBreakagePattern: string;

    @NgField({
        originalDataField: 'MomWeldingMethod',
        dataField: 'momWeldingMethod',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWeldingMethod',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momWeldingMethod: string;

    @NgField({
        originalDataField: 'MomInspectionper',
        dataField: 'momInspectionper',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInspectionper',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momInspectionper: string;

    @NgField({
        originalDataField: 'MomWeldCode',
        dataField: 'momWeldCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWeldCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momWeldCode: string;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoA3deEntity
    })
    momCreateEdit: AdministrativeInfoA3deEntity;
    @NgObject({
        dataField: 'momWeldType',
        originalDataField: 'MomWeldType',
        type: DgMomFgmWeldTypeCeC3Entity
    })
    momWeldType: DgMomFgmWeldTypeCeC3Entity;
    @NgObject({
        dataField: 'momWoodMaterial',
        originalDataField: 'MomWoodMaterial',
        type: DGMOMGLHQYCZGLB58dEntity
    })
    momWoodMaterial: DGMOMGLHQYCZGLB58dEntity;
    @NgObject({
        dataField: 'momSonMaterial',
        originalDataField: 'MomSonMaterial',
        type: DGMOMGLHQYCZGL9e28Entity
    })
    momSonMaterial: DGMOMGLHQYCZGL9e28Entity;
    @NgObject({
        dataField: 'momInspectionNode',
        originalDataField: 'MomInspectionNode',
        type: DgMomFgmTSnode807aEntity
    })
    momInspectionNode: DgMomFgmTSnode807aEntity;
    @NgObject({
        dataField: 'momInspectionType',
        originalDataField: 'MomInspectionType',
        type: DgMomFgmTSmethod7414Entity
    })
    momInspectionType: DgMomFgmTSmethod7414Entity;
}